package cl.mpazpro.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import cl.mpazpro.data.local.ResultEntity
import cl.mpazpro.data.repository.ResultRepository
import cl.mpazpro.model.Lesson
import cl.mpazpro.model.Subject
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

data class LessonState(
    val selectedIndex: Int? = null,
    val submitted: Boolean = false,
    val correct: Boolean? = null,
    val attemptsUsed: Int = 0,
    val loadingAttempts: Boolean = true,
    val saving: Boolean = false,
    val saveError: String? = null
)

class LearningViewModel(private val repository: ResultRepository) : ViewModel() {
    private val _state = MutableStateFlow(LessonState())
    val state: StateFlow<LessonState> = _state.asStateFlow()

    fun loadAttempts(lesson: Lesson) {
        viewModelScope.launch {
            val attempts = repository.countAttempts(lesson.id)
            _state.value = LessonState(attemptsUsed = attempts.coerceAtMost(3), loadingAttempts = false)
        }
    }

    fun choose(index: Int) {
        if (_state.value.attemptsUsed >= 3 || _state.value.saving) return
        _state.value = _state.value.copy(selectedIndex = index, submitted = false, correct = null, saveError = null)
    }

    fun submit(subject: Subject, lesson: Lesson) {
        val current = _state.value
        val selected = current.selectedIndex ?: return
        if (current.attemptsUsed >= 3 || current.saving) return
        val isCorrect = selected == lesson.correctIndex
        _state.value = current.copy(
            submitted = true,
            correct = isCorrect,
            attemptsUsed = current.attemptsUsed + 1,
            saving = true,
            saveError = null
        )
        viewModelScope.launch {
            try {
                repository.saveResult(
                    ResultEntity(
                        subjectId = subject.id,
                        subjectTitle = subject.title,
                        lessonId = lesson.id,
                        lessonTitle = lesson.title,
                        correctAnswers = if (isCorrect) 1 else 0
                    )
                )
                _state.value = _state.value.copy(saving = false)
            } catch (exception: Exception) {
                _state.value = _state.value.copy(saving = false, saveError = "No se pudo guardar el resultado. Intenta nuevamente.")
            }
        }
    }

    fun reset() { _state.value = LessonState() }
}

class LearningViewModelFactory(private val repository: ResultRepository) : ViewModelProvider.Factory {
    @Suppress("UNCHECKED_CAST")
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(LearningViewModel::class.java)) {
            return LearningViewModel(repository) as T
        }
        throw IllegalArgumentException("ViewModel desconocido: ${modelClass.name}")
    }
}

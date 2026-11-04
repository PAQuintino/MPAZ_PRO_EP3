package cl.mpazpro.viewmodel

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

enum class UserRole { STUDENT, TEACHER, UTP }

data class AccessState(
    val name: String = "",
    val role: UserRole = UserRole.STUDENT,
    val error: String? = null
)

class AccessViewModel : ViewModel() {
    private val _state = MutableStateFlow(AccessState())
    val state: StateFlow<AccessState> = _state.asStateFlow()

    fun updateName(value: String) {
        val clean = value.trim()
        val validationMessage = when {
            clean.isEmpty() -> null
            clean.length < 3 -> "El nombre debe tener al menos 3 caracteres."
            else -> null
        }
        _state.value = _state.value.copy(name = value, error = validationMessage)
    }
    fun updateRole(role: UserRole) {
        _state.value = _state.value.copy(role = role, error = null)
    }
    fun validate(): Boolean {
        val clean = _state.value.name.trim()
        if (clean.length < 3) {
            _state.value = _state.value.copy(error = "Escribe un nombre de al menos 3 caracteres.")
            return false
        }
        _state.value = _state.value.copy(name = clean, error = null)
        return true
    }
}

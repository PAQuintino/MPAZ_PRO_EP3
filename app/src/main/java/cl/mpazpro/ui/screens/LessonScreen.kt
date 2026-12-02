package cl.mpazpro.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.slideInVertically
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavType
import androidx.navigation.compose.*
import androidx.navigation.navArgument
import cl.mpazpro.model.DemoContent
import cl.mpazpro.model.Subject
import cl.mpazpro.ui.navigation.Routes
import cl.mpazpro.viewmodel.AccessViewModel
import cl.mpazpro.viewmodel.LearningViewModel
import cl.mpazpro.viewmodel.UserRole

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun LessonScreen(subject: Subject, lesson: cl.mpazpro.model.Lesson, vm: LearningViewModel, onBack: () -> Unit) {
    val state by vm.state.collectAsState()
    LaunchedEffect(lesson.id) { vm.loadAttempts(lesson) }
    Scaffold(topBar = { TopAppBar(title = { Text(lesson.title) }, navigationIcon = { TextButton(onClick = onBack) { Text("‹ Volver") } }) }) { padding ->
        Column(Modifier.fillMaxSize().padding(padding).padding(20.dp), verticalArrangement = Arrangement.spacedBy(14.dp)) {
            Text(subject.title, color = MaterialTheme.colorScheme.secondary, fontWeight = FontWeight.Bold)
            Text(lesson.instruction, fontSize = 18.sp)
            Card(colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.tertiaryContainer)) {
                Text(lesson.example, modifier = Modifier.padding(16.dp), fontSize = 20.sp, fontWeight = FontWeight.Medium)
            }
            Text(lesson.question, fontSize = 20.sp, fontWeight = FontWeight.Bold)
            lesson.options.forEachIndexed { index, option ->
                Row(verticalAlignment = Alignment.CenterVertically) {
                    RadioButton(selected = state.selectedIndex == index, onClick = { vm.choose(index) })
                    Text(option, modifier = Modifier.clickable { vm.choose(index) }.padding(vertical = 8.dp))
                }
            }
            Button(onClick = { vm.submit(subject, lesson) }, enabled = state.selectedIndex != null && state.attemptsUsed < vm.maxAttempts && !state.loadingAttempts && !state.saving, modifier = Modifier.fillMaxWidth()) {
                Text(if (state.saving) "Guardando..." else "Comprobar respuesta (${state.attemptsUsed}/${vm.maxAttempts} intentos)")
            }
            if (state.submitted) {
                Text(if (state.correct == true) "¡Muy bien! Respuesta correcta." else "Sigue practicando. Revisa el ejemplo.", color = if (state.correct == true) Color(0xFF16805D) else MaterialTheme.colorScheme.error, fontWeight = FontWeight.Bold)
            }
            state.saveError?.let { Text(it, color = MaterialTheme.colorScheme.error) }
            if (state.attemptsUsed >= vm.maxAttempts) Text("Has utilizado los ${vm.maxAttempts} intentos disponibles para esta actividad.", color = MaterialTheme.colorScheme.error)
        }
    }
}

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
fun SubjectScreen(subject: Subject, onBack: () -> Unit, onLesson: (cl.mpazpro.model.Lesson) -> Unit) {
    Scaffold(topBar = { TopAppBar(title = { Text(subject.title) }, navigationIcon = { TextButton(onClick = onBack) { Text("‹ Volver") } }) }) { padding ->
        LazyColumn(Modifier.fillMaxSize().padding(padding), contentPadding = PaddingValues(20.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
            item { Text(subject.description, fontSize = 16.sp) }
            items(subject.lessons) { lesson ->
                Card(onClick = { onLesson(lesson) }, modifier = Modifier.fillMaxWidth()) {
                    Column(Modifier.padding(18.dp)) {
                        Text(lesson.title, fontWeight = FontWeight.Bold, fontSize = 18.sp)
                        Text(lesson.instruction)
                        Text("Comenzar actividad ›", color = MaterialTheme.colorScheme.secondary, fontWeight = FontWeight.Bold)
                    }
                }
            }
        }
    }
}

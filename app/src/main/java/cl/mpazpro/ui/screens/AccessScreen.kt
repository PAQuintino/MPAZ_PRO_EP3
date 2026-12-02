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

@Composable
fun AccessScreen(vm: AccessViewModel, onBack: () -> Unit, onContinue: () -> Unit) {
    val state by vm.state.collectAsState()
    Scaffold { padding ->
        Column(Modifier.fillMaxSize().padding(padding).padding(24.dp), verticalArrangement = Arrangement.spacedBy(16.dp)) {
            Text("Acceso de demostración", fontSize = 26.sp, fontWeight = FontWeight.Bold)
            Text("Este acceso es local y no verifica credenciales reales.")
            OutlinedTextField(value = state.name, onValueChange = vm::updateName, label = { Text("Nombre del usuario") }, singleLine = true, modifier = Modifier.fillMaxWidth(), isError = state.error != null)
            state.error?.let { Text(it, color = MaterialTheme.colorScheme.error) }
            Text("Selecciona un rol")
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                FilterChip(selected = state.role == UserRole.STUDENT, onClick = { vm.updateRole(UserRole.STUDENT) }, label = { Text("Estudiante") })
                FilterChip(selected = state.role == UserRole.TEACHER, onClick = { vm.updateRole(UserRole.TEACHER) }, label = { Text("Docente") })
                FilterChip(selected = state.role == UserRole.UTP, onClick = { vm.updateRole(UserRole.UTP) }, label = { Text("UTP") })
            }
            Spacer(Modifier.height(8.dp))
            Button(onClick = onContinue, modifier = Modifier.fillMaxWidth()) { Text("Continuar") }
            TextButton(onClick = onBack) { Text("Volver") }
        }
    }
}

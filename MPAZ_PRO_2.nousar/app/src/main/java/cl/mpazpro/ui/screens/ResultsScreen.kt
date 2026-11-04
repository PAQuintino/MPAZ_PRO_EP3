package cl.mpazpro.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import cl.mpazpro.data.repository.ResultRepository
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ResultsScreen(repository: ResultRepository, onBack: () -> Unit) {
    val results by repository.observeResults().collectAsState(initial = emptyList())
    val total = results.size
    val correct = results.sumOf { it.correctAnswers }
    Scaffold(topBar = {
        TopAppBar(title = { Text("Resultados guardados") }, navigationIcon = {
            TextButton(onClick = onBack) { Text("‹ Volver") }
        })
    }) { padding ->
        LazyColumn(
            modifier = Modifier.fillMaxSize().padding(padding),
            contentPadding = PaddingValues(20.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            item {
                Text("Resumen de aprendizaje", fontSize = 24.sp, fontWeight = FontWeight.Bold)
                Text("Intentos registrados: $total · Respuestas correctas: $correct")
            }
            if (results.isEmpty()) {
                item { Text("Todavía no hay resultados. Completa una actividad para guardar tu primer registro.") }
            }
            items(results, key = { it.id }) { result ->
                Card(modifier = Modifier.fillMaxWidth()) {
                    Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                        Text(result.subjectTitle, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.primary)
                        Text(result.lessonTitle, fontWeight = FontWeight.SemiBold)
                        Text(if (result.correctAnswers == 1) "Respuesta correcta" else "Respuesta incorrecta")
                        Text(SimpleDateFormat("dd/MM/yyyy HH:mm", Locale.getDefault()).format(Date(result.completedAt)), style = MaterialTheme.typography.bodySmall)
                    }
                }
            }
        }
    }
}

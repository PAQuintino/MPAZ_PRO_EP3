package cl.mpazpro.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val Palette = lightColorScheme(
    primary = Color(0xFF17324D),
    onPrimary = Color.White,
    secondary = Color(0xFF1D9A8A),
    onSecondary = Color.White,
    tertiary = Color(0xFFFFC857),
    onTertiary = Color(0xFF17324D),
    background = Color(0xFFF5F8FC),
    surface = Color.White,
    onSurface = Color(0xFF203040),
    onSurfaceVariant = Color(0xFF526779),
    tertiaryContainer = Color(0xFFFFF3D7),
    onTertiaryContainer = Color(0xFF17324D)
)

object SubjectPalette {
    val lenguaje = Color(0xFFE2F4EF)
    val matematica = Color(0xFFFFEBC2)
    val ciencias = Color(0xFFDCEBFF)
    val historia = Color(0xFFF3E2FF)
}

fun subjectColor(subjectId: String): Color = when (subjectId) {
    "lenguaje" -> SubjectPalette.lenguaje
    "matematica" -> SubjectPalette.matematica
    "ciencias" -> SubjectPalette.ciencias
    "historia" -> SubjectPalette.historia
    else -> Color.White
}

@Composable
fun MpazTheme(content: @Composable () -> Unit) {
    MaterialTheme(colorScheme = Palette, content = content)
}

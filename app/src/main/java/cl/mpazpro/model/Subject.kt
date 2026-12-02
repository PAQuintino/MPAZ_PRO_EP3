
package cl.mpazpro.model

data class Subject(
    val id: String,
    val title: String,
    val description: String,
    val colorHex: Long,
    val lessons: List<Lesson>
)

data class Lesson(
    val id: String,
    val activityId: Long,
    val title: String,
    val instruction: String,
    val example: String,
    val question: String,
    val options: List<String>,
    val correctIndex: Int
)

object DemoContent {
    val subjects = listOf(
        Subject(
            "lenguaje",
            "Lenguaje y Comunicación",
            "Leemos, comprendemos y creamos historias.",
            0xFFE2F4EF,
            listOf(
                Lesson(
                    "l1",
                    9L,
                    "Comprensión lectora",
                    "Lee la oración y elige la respuesta correcta.",
                    "La mariposa vuela sobre una flor.",
                    "¿Qué animal vuela?",
                    listOf("El pez", "La mariposa", "El perro"),
                    1
                ),
                Lesson(
                    "l2",
                    10L,
                    "Palabras y sonidos",
                    "Observa las opciones y elige la palabra que empieza con M.",
                    "M de mariposa",
                    "¿Cuál empieza con M?",
                    listOf("Sol", "Mesa", "Luna"),
                    1
                )
            )
        ),

        Subject(
            "matematica",
            "Matemática",
            "Resolvemos desafíos con números.",
            0xFFFFEBC2,
            listOf(
                Lesson(
                    "m1",
                    11L,
                    "Sumas",
                    "Cuenta y resuelve.",
                    "3 + 2 = ?",
                    "¿Cuánto es 3 + 2?",
                    listOf("4", "5", "6"),
                    1
                ),
                Lesson(
                    "m2",
                    12L,
                    "Restas",
                    "Piensa cuántos quedan.",
                    "5 - 1 = ?",
                    "¿Cuánto es 5 - 1?",
                    listOf("3", "4", "5"),
                    1
                )
            )
        ),

        Subject(
            "ciencias",
            "Ciencias Naturales",
            "Descubrimos los seres vivos y nuestro entorno.",
            0xFFDCEBFF,
            listOf(
                Lesson(
                    "c1",
                    1L,
                    "Seres vivos",
                    "Identifica un ser vivo.",
                    "Las plantas necesitan agua y luz.",
                    "¿Cuál es un ser vivo?",
                    listOf("Una piedra", "Una planta", "Una silla"),
                    1
                ),
                Lesson(
                    "c2",
                    2L,
                    "Los sentidos",
                    "Usamos nuestros sentidos para conocer el mundo.",
                    "Los ojos nos ayudan a ver.",
                    "¿Con qué sentido vemos?",
                    listOf("Vista", "Oído", "Gusto"),
                    0
                )
            )
        ),

        Subject(
            "historia",
            "Historia, Geografía y Ciencias Sociales",
            "Conocemos nuestra comunidad y el mundo.",
            0xFFF3E2FF,
            listOf(
                Lesson(
                    "h1",
                    13L,
                    "La comunidad",
                    "Reconoce espacios de la comunidad.",
                    "La escuela es un lugar para aprender.",
                    "¿Dónde aprendemos con nuestros compañeros?",
                    listOf("Escuela", "Hospital", "Aeropuerto"),
                    0
                ),
                Lesson(
                    "h2",
                    14L,
                    "Orientación",
                    "Reconoce lugares que nos rodean.",
                    "Los mapas representan lugares.",
                    "¿Qué representa un mapa?",
                    listOf("Una canción", "Un lugar", "Una comida"),
                    1
                )
            )
        )
    )
}

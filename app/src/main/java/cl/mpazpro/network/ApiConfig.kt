package cl.mpazpro.network

object ApiConfig {
    // Android Emulator: 10.0.2.2 apunta al localhost del computador.
    // Cambia la IP si ejecutas la app en un dispositivo físico.
    const val USERS_URL = "http://10.0.2.2:8081/"
    const val CONTENT_URL = "http://10.0.2.2:8082/"
    const val ACTIVITIES_URL = "http://10.0.2.2:8083/"
    const val PROGRESS_URL = "http://10.0.2.2:8084/"
}

# Comunicación Android

Se incorporó Retrofit, Gson y OkHttp con interfaces tipadas para los cuatro servicios.

- Emulador Android: `10.0.2.2` apunta al host.
- Usuarios: puerto 8081.
- Contenidos: puerto 8082.
- Actividades: puerto 8083.
- Progreso: puerto 8084.

Las interfaces están preparadas, pero la conexión funcional requiere iniciar los servicios Spring Boot. Para dispositivo físico, reemplaza `10.0.2.2` por la IP LAN del computador y usa una configuración segura para producción (HTTPS).

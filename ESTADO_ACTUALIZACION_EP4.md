# Estado de actualización EP4 - MPAZ PRO

## Cambios incluidos
- Dependencias Retrofit, Gson y OkHttp en Android.
- Permiso INTERNET y tráfico HTTP habilitado para pruebas locales.
- Configuración de URLs para emulador Android (`10.0.2.2`).
- Modelos DTO e interfaces Retrofit para usuarios, contenidos, actividades y progreso.
- Cuatro proyectos Spring Boot independientes con CRUD REST y persistencia JPA/MySQL.
- Docker Compose para iniciar MySQL.
- Límite de intentos centralizado en `LearningViewModel` y consumido por `LessonScreen`.
- El contador de intentos aumenta después de guardar el resultado localmente.

## Pendiente para considerar EP4 completo
- Ejecutar Gradle Sync y compilar en Android Studio.
- Ejecutar `mvn test` y `mvn package` en los cuatro microservicios.
- Conectar las pantallas y ViewModels Android con los endpoints (las interfaces Retrofit ya están preparadas, pero no reemplazan todavía todos los flujos locales).
- Configurar y mostrar una API externa dentro de la interfaz Android.
- Completar pruebas unitarias y medir cobertura mínima del 80% de la lógica.
- Probar CRUD end-to-end y generar APK release firmado.

## Validación de este paquete
Se verificó la estructura del ZIP y la consistencia estática de los archivos generados. No se pudo ejecutar Gradle: el entorno no tiene la distribución Gradle 8.9 descargada y no pudo acceder a `services.gradle.org`. Tampoco se pudo ejecutar Maven en este entorno. Por tanto, no se afirma que la compilación haya sido validada.

## Configuración de desarrollo
Las URLs `10.0.2.2` son para el emulador Android estándar. Para un teléfono físico, reemplazarlas por la IP LAN del computador. El uso de HTTP sin cifrado es solo para desarrollo local; producción requiere HTTPS.

# MPAZ PRO 2.º

Aplicación móvil educativa desarrollada en **Android Studio**, utilizando **Kotlin**, **Jetpack Compose** y **Material Design 3**.

El proyecto busca apoyar el aprendizaje de estudiantes de Segundo Básico de la **Escuela Escritora Marcela Paz**, organizando contenidos y actividades de ejemplo para las cuatro asignaturas principales del nivel.

---

## Contexto del proyecto

La aplicación se basa en el caso de DSY1105 — Desarrollo de Aplicaciones Móviles. El caso identifica la necesidad de centralizar contenidos, ejercicios y evaluaciones que actualmente se trabajan con guías impresas, y facilitar instrucciones breves, apoyos visuales y seguimiento del aprendizaje.

## Integrantes

- Pablo Quintino — desarrollo individual del proyecto.

## Tecnologías utilizadas

- Kotlin
- Android Studio
- Jetpack Compose
- Material Design 3
- MVVM
- ViewModel y StateFlow
- Navigation Compose
- Room / SQLite (persistencia local funcional de intentos y resultados)
- Coroutines / Flow
- Gradle Kotlin DSL
- Git y GitHub

## Funcionalidades principales

### Inicio

Pantalla principal con el título MPAZ PRO 2.º y acceso a las asignaturas mediante tarjetas visuales.

### Asignaturas

La aplicación contempla las cuatro asignaturas definidas en el caso:

- Lenguaje y Comunicación.
- Matemática.
- Ciencias Naturales.
- Historia, Geografía y Ciencias Sociales.

Cada asignatura contiene lecciones y actividades demostrativas con instrucciones, un ejemplo y preguntas de selección múltiple.

### Actividades y retroalimentación

El estudiante puede seleccionar una respuesta, comprobarla y recibir retroalimentación. El prototipo limita a dos los intentos por actividad y recupera el contador desde Room al volver a abrir la actividad.

### Acceso por rol — demostración

Incluye un formulario local que permite ingresar un nombre y seleccionar Estudiante, Docente o UTP. Este flujo es demostrativo: no autentica credenciales ni aplica permisos de seguridad reales.

### Resultados y persistencia

Cada respuesta enviada se registra en Room mediante LearningViewModel → ResultRepository → ResultDao. La pantalla de resultados observa los registros mediante Flow y muestra el historial local, incluso después de cerrar y volver a abrir la aplicación.

### Interfaz y recursos

La interfaz usa una paleta centralizada en Theme.kt, tarjetas de Material 3 y animación de entrada. La pantalla de inicio integra dos recursos nativos: captura de imagen mediante la aplicación de cámara del dispositivo y selección de imagen mediante el Photo Picker del sistema Android. Estas APIs delegan el acceso al sistema y no requieren solicitar permisos generales de cámara o almacenamiento.

---

## Arquitectura y estructura

```text
MPAZ_PRO_2/
├── app/
│   └── src/
│       ├── androidTest/java/cl/mpazpro/
│       ├── main/
│       │   ├── java/cl/mpazpro/
│       │   │   ├── data/
│       │   │   │   ├── local/          # Room: Database, DAO y Entity
│       │   │   │   └── repository/     # Acceso a los datos
│       │   │   ├── model/              # Asignaturas y lecciones
│       │   │   ├── network/            # Reservado para futura API; sin backend configurado
│       │   │   ├── ui/
│       │   │   │   ├── components/     # Componentes reutilizables
│       │   │   │   ├── navigation/     # Rutas de navegación
│       │   │   │   ├── screens/        # Pantallas de la app
│       │   │   │   ├── theme/          # Paleta y tema Material 3
│       │   │   │   └── App.kt          # Navegación y composición raíz
│       │   │   ├── viewmodel/          # Estado y lógica de presentación
│       │   │   └── MainActivity.kt     # Punto de entrada
│       │   └── res/                    # Recursos Android
│       └── test/java/cl/mpazpro/       # Prueba unitaria de ejemplo
├── gradle/wrapper/
├── app/build.gradle.kts
├── build.gradle.kts
├── settings.gradle.kts
├── gradle.properties
├── gradlew / gradlew.bat
├── Roadmap_MPAZ_PRO.html
└── Documento_Explicativo_MPAZ_PRO.docx
```

### Responsabilidades por capa

- **ui/screens:** pantallas completas y presentación.
- **ui/components:** elementos visuales reutilizables.
- **viewmodel:** estado de pantalla y reglas de presentación.
- **model:** estructuras de datos del dominio educativo.
- **data/local:** base de datos local con Room.
- **data/repository:** capa intermedia para el acceso a datos.
- **ui/navigation:** identificadores de rutas.

## Cómo ejecutar el proyecto

1. Descomprime el ZIP.
2. Abre la carpeta `MPAZ_PRO_2` en Android Studio.
3. Espera a que Gradle sincronice las dependencias.
4. Usa JDK 17 si Android Studio lo solicita.
5. Ejecuta la app en un emulador o dispositivo Android.
6. Prueba las cuatro asignaturas, la navegación y las validaciones del formulario.

## Estado y limitaciones conocidas

- El proyecto es un prototipo educativo con contenido de ejemplo, no material pedagógico oficial validado.
- La autenticación y los roles son demostrativos.
- El límite de intentos se mantiene en memoria y se reinicia al cerrar la app.
- Room y Repository están definidos, pero la persistencia de resultados aún debe conectarse al flujo de actividades y a un informe.
- No hay backend REST ni sincronización remota configurados.
- La compilación y las pruebas deben ejecutarse en Android Studio antes de presentar el proyecto como terminado.

## Evaluación y defensa

El proyecto se orienta a los criterios de DSY1105: diseño visual, navegación, formularios y validación, estado, arquitectura modular, persistencia local, recursos nativos y animaciones. La existencia de una clase no demuestra por sí sola que un criterio esté completado; cada flujo debe probarse y explicarse durante la defensa.

Consulta `Documento_Explicativo_MPAZ_PRO.docx` para revisar responsabilidades de archivos y preguntas de defensa, y `Roadmap_MPAZ_PRO.html` para seguir el plan de aprendizaje.


## Persistencia local (flujo EP3)

- `ResultEntity`: registra asignatura, actividad, resultado y fecha.
- `ResultDao`: inserta registros, observa el historial y cuenta los intentos por actividad.
- `MpazDatabase`: instancia Room/SQLite.
- `ResultRepository`: abstrae el acceso al DAO.
- `LearningViewModel`: valida la selección, limita a dos intentos y solicita el guardado en una corrutina.
- `ResultsScreen`: observa el historial con `Flow` y `collectAsState`.

La base de datos se declara en versión 2 y utiliza `fallbackToDestructiveMigration` para este prototipo académico; al cambiar el esquema se recrea la base local y se pierden registros anteriores. Para una aplicación productiva se debe implementar una migración explícita.

## Recursos nativos y permisos

1. **Cámara:** `ActivityResultContracts.TakePicturePreview()` solicita una captura a una aplicación de cámara externa y recibe una miniatura.
2. **Galería/fotos:** `ActivityResultContracts.PickVisualMedia()` abre el selector de fotos del sistema y entrega acceso únicamente al elemento elegido.

No se declaran `CAMERA` ni permisos amplios de almacenamiento porque no se accede directamente al hardware ni se recorre el almacenamiento: las operaciones son ejecutadas por componentes del sistema Android mediante contratos de actividad.

## Validación de acceso

`AccessViewModel` centraliza la validación del nombre: elimina espacios externos y exige al menos tres caracteres. El acceso sigue siendo demostrativo y no autentica usuarios ni contraseñas.

## Pruebas unitarias

Se incluyen pruebas de la regla de validación del nombre para valores inválidos y válidos.

## Verificación antes de la entrega

Abrir el proyecto en Android Studio, sincronizar Gradle y ejecutar `:app:assembleDebug` y `testDebugUnitTest`. La compilación debe verificarse en un equipo con Android SDK 35 y acceso a la distribución Gradle 8.9.


## Actualización EP4
- Se incorporó capa Retrofit tipada para los cuatro microservicios.
- Se añadió permiso INTERNET y configuración de desarrollo para HTTP local.
- Se centralizó el límite de intentos del ViewModel y la pantalla.
- Se añadió carpeta `backend/` con cuatro proyectos Spring Boot independientes y Docker Compose para MySQL.
- Revisar `backend/README.md` y `app/src/main/java/cl/mpazpro/network/README.md`.

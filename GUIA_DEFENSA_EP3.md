# MPAZ PRO 2.º — Guía de demostración EP3

Esta guía describe el flujo implementado y una secuencia breve para demostrarlo. No reemplaza la ejecución real en Android Studio.

## 1. Validación centralizada

1. Abrir `AccessScreen.kt` y ubicar el `OutlinedTextField`.
2. Explicar que la pantalla envía cambios a `AccessViewModel.updateName()`.
3. Abrir `AccessViewModel.kt` y mostrar la regla: el nombre debe tener al menos tres caracteres.
4. Ejecutar la app: probar `Al` y luego `Ana`; el primer valor debe mostrar error y el segundo permitir continuar.

## 2. Persistencia local Room

Explicar el flujo:

`LessonScreen → LearningViewModel → ResultRepository → ResultDao → MpazDatabase/Room → SQLite`.

Demostración:

1. Abrir una asignatura y una actividad.
2. Seleccionar una alternativa y pulsar **Comprobar respuesta**.
3. Explicar que `LearningViewModel.submit()` calcula si la respuesta es correcta y guarda un `ResultEntity` usando una corrutina.
4. Volver al acceso de demostración y entrar al panel de resultados.
5. Mostrar el registro con asignatura, actividad, resultado y fecha.
6. Cerrar y abrir la aplicación; repetir el paso 4 para verificar que el registro continúa almacenado.

## 3. Gestión de estado e intentos

- `StateFlow` expone el estado de la actividad desde `LearningViewModel`.
- `collectAsState()` permite que Compose observe ese estado y recomponga la pantalla.
- Room conserva el historial de intentos; `loadAttempts()` consulta cuántos registros existen para esa actividad.
- El botón se bloquea al llegar a dos intentos.
- `remember` se usa en la interfaz para estado visual local; no es almacenamiento permanente.

## 4. Recursos nativos

En la pantalla de inicio:

1. Pulsar **Abrir cámara** y capturar una imagen. Se utiliza `ActivityResultContracts.TakePicturePreview()`.
2. Pulsar **Abrir galería** y seleccionar una imagen. Se utiliza `ActivityResultContracts.PickVisualMedia()`.
3. Mostrar que la imagen seleccionada aparece en la interfaz.

Permisos: no se solicita `CAMERA` ni permiso general de almacenamiento porque se delega la operación a la aplicación de cámara y al Photo Picker del sistema Android. El usuario autoriza cada acción y el acceso queda limitado a la imagen elegida.

## 5. Arquitectura MVVM

- `ui/screens`: presentación y eventos de interfaz.
- `viewmodel`: estado y reglas de presentación.
- `model`: asignaturas y actividades.
- `data/local`: Entity, DAO y Database de Room.
- `data/repository`: abstracción de acceso a datos.

La UI no consulta directamente el DAO. El ViewModel utiliza el Repository para guardar y la pantalla de resultados observa el Flow expuesto por el Repository.

## 6. Nuevo componente o módulo durante la defensa

La rúbrica pide incorporar un módulo/clase/componente en vivo. Practicar una modificación pequeña y controlada, por ejemplo crear un componente visual reutilizable en `ui/components` y llamarlo desde una pantalla. Antes de hacerlo, identificar sus parámetros, responsabilidad y ubicación en MVVM. No modificar directamente la base de datos durante esa demostración.

## 7. Verificación obligatoria en Android Studio

1. Abrir la carpeta `MPAZ_PRO_2`.
2. Sincronizar Gradle con JDK 17 y Android SDK 35.
3. Ejecutar `:app:assembleDebug`.
4. Ejecutar `testDebugUnitTest`.
5. Probar cámara, Photo Picker, acceso, actividades, límite de intentos e historial de resultados en un dispositivo o emulador.

**Nota técnica:** el esquema Room está en versión 2 y usa `fallbackToDestructiveMigration()` para este prototipo. Si se instala sobre una versión anterior con esquema distinto, Room recreará la base y eliminará los registros antiguos. En una aplicación productiva se debe sustituir por una migración explícita.

MedidoresApp
📌 Descripción
Aplicación Android desarrollada en Kotlin + Jetpack Compose, que permite registrar y gestionar mediciones de distintos servicios (agua, luz, gas).
Incluye persistencia con Room, arquitectura con DAO, Repository y ViewModel, y navegación entre pantallas con Navigation Compose.

⚙️ Tecnologías utilizadas
Kotlin 1.9.24

Android Gradle Plugin 8.5.2

Jetpack Compose BOM 2024.04.01

Room 2.6.1

Coroutines

Navigation Compose 2.7.7

📂 Estructura principal
MainActivity.kt → Configuración de navegación y pantallas.

ListaMedicionesScreen.kt → Pantalla de listado con íconos vectoriales.

FormularioMedicionScreen.kt → Pantalla de registro con validaciones y fecha automática.

database/MedicionDatabase.kt → Configuración de Room.

repository/MedicionRepository.kt → Lógica de acceso a datos.

viewmodel/MedicionViewModel.kt → Gestión de estado con Flow y coroutines.

res/values/strings.xml → Recursos en español.

res/values-en/strings.xml → Recursos en inglés.

res/drawable/ → Íconos vectoriales (agua, luz, gas).

🎥 Evidencias
Los videos de ejecución y pruebas están disponibles en la carpeta de respaldo en Google Drive:

Video 1: Registro y listado de mediciones.

Video 2: Eliminación de registros y navegación.

Video 3: Íconos vectoriales en listado.

Video 4: Multiidioma (ES/EN) en ejecución.

🚀 Instrucciones de ejecución
Abrir el proyecto en Android Studio (versión compatible con AGP 8.5.2).

Sincronizar con Gradle (File → Sync Project with Gradle Files).

Ejecutar en emulador o dispositivo físico con API 24+.

Probar las funciones de listado, formulario y navegación.

✅ Estado actual
Arquitectura completa (Room, DAO, Repository, ViewModel).

Navegación entre pantallas implementada.

Íconos vectoriales agregados.

Multiidioma español/inglés configurado.

Fecha automática en registros.

Evidencias grabadas y respaldadas en Drive.
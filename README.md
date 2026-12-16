# PlanEscapadas — examen Android 2.º DAM

Abre la carpeta raíz (la que contiene `settings.gradle.kts`) con Android Studio.
- JDK 17, SDK Android 35, Gradle Wrapper 8.9.
- Sincroniza Gradle y ejecuta `app` en un emulador o dispositivo Android 7.0 o posterior.
- Se necesita Internet la primera vez si faltan dependencias. Después los datos de la app son locales.
- La app funciona en modo de demostración, sin cuentas ni configuración de Firebase/Cloudinary. Retrofit usa un interceptor con JSON ficticio; la búsqueda `error` simula un HTTP 503.
- Los ejercicios E y F se resuelven en código real del SDK y en `firestore.rules`, pero no se ejecutan contra servicios externos.
- Busca los comentarios `TODO EXAMEN` (A1 a F3). Los métodos provisionales permiten abrir y usar la aplicación aunque no cumplan todavía todos los requisitos.
- La primera apertura carga tres planes del usuario `demo` y uno ficticio de `otro`. Para recuperar los datos iniciales, borra los datos de la app desde Ajustes o reinstálala.
- Consulta el enunciado PDF para conocer los requisitos y la entrega.

## Compatibilidad del entorno
El archivo `gradle/gradle-daemon-jvm.properties` fija Java 17 para el daemon de Gradle. Si Android Studio admite esta configuración y detecta un JDK 17 instalado, lo seleccionará. Gradle 8.9 no descarga automáticamente el JDK del daemon.

Si aparece una advertencia de JVM (por ejemplo Java 25), abre Settings > Build, Execution, Deployment > Build Tools > Gradle y selecciona JDK 17 en Gradle JDK (Download JDK > 17 si no está instalado). Después sincroniza el proyecto. No hace falta cambiar Java del sistema ni las versiones de Gradle.

Si falta Android SDK 35, instálalo en Tools > SDK Manager. Se recomienda sincronizar y ejecutar una vez antes de la prueba, con Internet disponible para las dependencias iniciales.

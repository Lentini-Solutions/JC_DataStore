# JC DataStore

Aplicación Android de ejemplo construida con Kotlin y Jetpack Compose para practicar persistencia local con `DataStore`.

## Objetivo

Este proyecto fue creado con fines de aprendizaje. La app permite:

- registrar un nombre de usuario
- guardar países en almacenamiento local
- recuperar y mostrar los datos persistidos
- practicar manejo de estado en Compose

## Stack

- Kotlin
- Jetpack Compose
- Material 3
- AndroidX DataStore Preferences
- Gradle Kotlin DSL

## Arquitectura

El proyecto usa una estructura simple orientada a aprendizaje, con responsabilidades separadas por capa:

- `MainActivity` actúa como punto de entrada de la app y coordinador del estado principal.
- `screens/` contiene la UI principal construida con Compose.
- `components/` agrupa composables reutilizables, como diálogos.
- `datastore/` encapsula el acceso a persistencia local con `DataStore`.
- `keys/` centraliza las claves usadas para guardar y leer preferencias.
- `ui/theme/` define colores, tipografías y tema visual de Compose.

Flujo general:

1. La UI dispara eventos como guardar usuario o agregar país.
2. `MainActivity` recibe esos eventos y coordina la lógica.
3. `DataStoreSource` persiste o recupera los datos.
4. El estado actualizado vuelve a la UI y Compose recompone la pantalla.

## Estructura de Packages

```text
com.example.jcdatastore
├── MainActivity.kt
├── components
│   └── Dialog.kt
├── datastore
│   └── DataStoreSource.kt
├── keys
│   └── Keys.kt
├── screens
│   └── MainScreen.kt
└── ui
    └── theme
        ├── Color.kt
        ├── Theme.kt
        └── Type.kt
```

## Requisitos

- Android Studio reciente
- JDK 11
- Android SDK configurado
- `minSdk 24`

## Ejecución

1. Abrí el proyecto en Android Studio.
2. Sincronizá Gradle.
3. Ejecutá la app en un emulador o dispositivo.

También podés compilar desde terminal con:

```bash
./gradlew assembleDebug
```

## Propósito Educativo

Este repositorio es solo para uso educativo y de referencia personal.

Podés usarlo para:

- estudiar la estructura de una app Android simple
- revisar ejemplos de Compose
- practicar persistencia con DataStore
- hacer pruebas locales de aprendizaje

No está autorizado su uso comercial, redistribución como producto propio ni reutilización con fines distintos a los educativos sin permiso expreso del autor.

## Licencia

Este proyecto incluye una licencia de uso educativo. Ver [LICENSE](LICENSE).

# RavenChallenge - Hacker News Client

Cliente de Hacker News enfocado en Android que permite consumir, filtrar y persistir noticias sobre Android utilizando la API de Algolia.  
La aplicación está diseñada con un enfoque offline-first, garantizando acceso a la información incluso sin conexión, junto con una experiencia fluida basada en Jetpack Compose y arquitectura moderna.

---

## 📱 Preview

md ![List](./screens/list_news.jpeg) ![Swipe Delete](./screens/delete_item.jpeg) ![Confirm Delete](./screens/confirm_delete_item.jpeg) ![Loading history](./screens/loading_history.jpeg) ![Detail](./screens/detail_news.jpeg)

---

## 🚀 Features

- Consumo de noticias en tiempo real desde Hacker News (Algolia API)
- Soporte offline mediante estrategia Cache-First
- Persistencia local con Room (SSOT)
- Eliminación de artículos con Swipe to Dismiss
- Blacklist persistente para evitar reaparición de ítems eliminados
- Pull-to-refresh con animación personalizada
- Vista de detalle integrada con WebView

---

## 🧱 Tech Stack

- Language: Kotlin
- UI: Jetpack Compose
- Architecture: Clean Architecture + MVVM + UDF
- DI: Hilt (Dagger)
- Database: Room
- Networking: Retrofit + OkHttp
- State Management: StateFlow
- Testing: JUnit + MockK + Turbine
- Pagination: Custom dynamic pagination + DataStore

---

## 🏗️ Architecture

El proyecto sigue Clean Architecture, dividido en tres capas:

- Data Layer: Repositorios, DAOs, API Services y DataStore
- Domain Layer: UseCases (ej. GetNews, DeleteHit) sin dependencias de Android
- Presentation Layer: ViewModel con un único ViewState y flujo de Actions

La UI es completamente reactiva y desacoplada, respondiendo únicamente a cambios de estado.

---

## 🤔 Technical Decisions

- Cache-First Strategy: Prioriza datos locales para soportar offline y mejorar tiempos de respuesta
- Single Source of Truth (Room): Garantiza consistencia entre UI y datos
- Unidirectional Data Flow (UDF): Evita estados inconsistentes en Compose
- Persistent Blacklist: Los ítems eliminados no reaparecen tras sincronización
- Modular Responsibility: Separación clara entre capas para facilitar testing y mantenimiento

---

## 🧪 Testing

Se implementaron pruebas unitarias en el ViewModel:

- Casos cubiertos:
    - Carga exitosa
    - Manejo de errores
    - Eliminación y filtrado de datos

Ejecutar tests:

bash ./gradlew test

---

## ⚙️ Getting Started

bash git clone https://github.com/freektzon18/RavenChallenge.git cd RavenChallenge ./gradlew assembleDebug

Requisitos:
- Android Studio Ladybug o superior
- Android 7.0 (API 24) o superior

---

## 🎨 UX / UI

- Diseño personalizado con tema Dark / Neon
- Animaciones de carga custom
- Soporte para gestos (swipe, pull-to-refresh)
- Feedback táctil (vibración)

---

## 📌 Notes

Este proyecto fue desarrollado como prueba técnica, pero con un enfoque en estándares reales de producción:
arquitectura escalable, buenas prácticas de codificación y una experiencia de usuario cuidadosamente pulida.

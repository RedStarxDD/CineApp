# 🎬 CineExpress App

## 📝 Descripción
CineExpress App es una aplicación Android enfocada en la experiencia de cine, donde el usuario puede explorar películas, cines, funciones y butacas disponibles, además de gestionar su acceso dentro de la app.

## ✨ Características
- 🔐 Inicio de sesión de usuario.
- 🎥 Visualización de catálogo de películas.
- 🏢 Consulta de cines disponibles.
- 🕒 Revisión de funciones por película/cine.
- 💺 Selección y visualización de butacas.
- 🎟️ Módulo de entradas dentro del flujo de navegación.
- 🌐 Consumo de datos remotos mediante API.
- 🧭 Navegación por secciones con menú lateral.

## 🧰 Stack Tecnológico
- 📱 **Plataforma:** Android (SDK 28+).
- 💻 **Lenguaje principal:** Kotlin.
- 🏗️ **Arquitectura UI:** Fragments + ViewModel + ViewBinding.
- 🔀 **Navegación:** Navigation Component.
- 🌍 **Red/API:** Retrofit + Gson Converter.
- 🗃️ **Persistencia local:** SharedPreferences y componentes DAO/SQLite.
- 🎨 **UI:** Material Design + XML layouts.
- ⚙️ **Build system:** Gradle (Kotlin DSL).

## 🔄 Flujo general
1. 👋 El usuario abre la aplicación e ingresa desde la pantalla principal.
2. ✅ Tras autenticarse, se habilita la experiencia de navegación.
3. 🎬 Explora películas disponibles.
4. 🏢 Selecciona cines.
5. 🕒 Revisa funciones según disponibilidad.
6. 💺 Visualiza/selecciona butacas.
7. 🎟️ Continúa hacia la sección de entradas para completar su recorrido.

## 📂 Estructura general del proyecto
- `app/src/main/java/com/usil/trabajo_final/controller`: actividades y controladores principales.
- `app/src/main/java/com/usil/trabajo_final/ui`: pantallas por módulo (home, películas, cines, funciones, butacas, entradas).
- `app/src/main/java/com/usil/trabajo_final/database`: cliente API, DAOs y utilidades de datos.
- `app/src/main/java/com/usil/trabajo_final/model`: modelos de dominio.
- `app/src/main/res`: layouts, recursos visuales, navegación y valores.

## 📌 Notas relevantes
- 📶 La aplicación depende de conectividad para operaciones con servicios remotos.
- 🔒 El proyecto declara varios permisos de Android relacionados con red, ubicación y llamadas.
- 🧪 Incluye estructura base para pruebas unitarias e instrumentadas.

## 🚀 Estado
Proyecto académico/funcional en evolución, con base sólida para seguir ampliando funcionalidades del flujo de compra y gestión de entradas.

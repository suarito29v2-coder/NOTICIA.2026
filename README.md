# 📱 UTEQ Noticias – Aplicación Android

Aplicación móvil nativa desarrollada en Kotlin para consultar y visualizar información institucional de la Universidad Técnica Estatal de Quevedo (UTEQ), mediante el SDK de Supabase.

La aplicación permite acceder a noticias institucionales, videos de resúmenes semanales y revistas mensuales, utilizando interfaces gráficas personalizadas con los colores institucionales de la universidad.

## 📸 Capturas de pantalla
<img width="663" height="483" alt="image" src="https://github.com/user-attachments/assets/f6e0b340-49ca-45a6-bf9e-5b135f0b69b1" />
<img width="210" height="489" alt="image" src="https://github.com/user-attachments/assets/b8811d41-b911-4794-b69e-065ce186a706" />
<img width="230" height="481" alt="image" src="https://github.com/user-attachments/assets/754569e4-dd80-4c7f-9f50-9ea3795eed6d" />




## 🎯 Objetivo del proyecto

Desarrollar una aplicación móvil Android que permita consultar información institucional de la UTEQ mediante la integración de Supabase, ListView, adaptadores personalizados y la librería Glide.

## ✨ Funcionalidades

### 📰 Noticias institucionales

- Visualización de las últimas 10 noticias.
- Categoría de la noticia.
- Título de la publicación.
- Imagen representativa.
- Fecha de publicación.
- Enlace al sitio web institucional.
- Orden descendente por fecha.

### 🎥 Videos de resúmenes semanales

- Visualización de los últimos 10 videos.
- Título del video.
- Imagen de portada.
- Fecha de publicación.
- Enlace directo a YouTube.
- Apertura de videos mediante Intent.

### 📚 Revistas mensuales

- Visualización de las últimas 10 revistas.
- Imagen de portada.
- Año y mes de publicación.
- Enlace al documento PDF.
- Orden descendente por año y mes.

## 🛠️ Tecnologías utilizadas

| Tecnología | Descripción |
|------------|-------------|
| Android Studio | Entorno de desarrollo |
| Kotlin | Lenguaje de programación |
| XML | Diseño de interfaces gráficas |
| Supabase | Plataforma de base de datos |
| PostgreSQL | Motor de base de datos |
| ListView | Visualización de registros |
| BaseAdapter | Adaptadores personalizados |
| ViewHolder | Optimización de elementos |
| Glide | Carga de imágenes desde Internet |
| Coroutines | Procesamiento asíncrono |
| Intent | Apertura de enlaces externos |
| Gradle | Compilación del proyecto |

## ⚙️ Requisitos del sistema

| Componente | Versión |
|------------|---------|
| Android mínimo | Android 8.0 (API 26) |
| Android SDK | API 36 |
| Build Tools | 36.0.0 |
| JDK | 21 |
| Gradle Wrapper | 8.13 |
| Android Gradle Plugin | 8.13.2 |
| Kotlin | 2.3.20 |
| JVM Target | 17 |

## 🗄️ Base de datos Supabase

La aplicación utiliza tres tablas para almacenar y consultar la información institucional.

| Tabla | Contenido |
|-------|-----------|
| noticias | Noticias institucionales |
| videos | Videos de resúmenes semanales |
| revistas | Revistas mensuales en PDF |

### Configuración de la base de datos

Ejecutar los siguientes archivos en el SQL Editor de Supabase:

1. [01_schema.sql](https://github.com/suarito29v2-coder/noticia/blob/main/supabase/01_schema.sql)
2. [02_security.sql](https://github.com/suarito29v2-coder/noticia/blob/main/supabase/02_security.sql)

Mantener habilitada la Data API para el esquema `public` y cargar los registros correspondientes en las tres tablas.

## 🔐 Configuración de Supabase

Agregar las siguientes propiedades en el archivo `local.properties`:

```properties
SUPABASE_URL=https://TU_PROYECTO.supabase.co
SUPABASE_KEY=TU_CLAVE_PUBLICA
```

Utilizar únicamente una clave pública Publishable o anon.

El archivo `local.properties` está excluido del repositorio mediante `.gitignore`.

La seguridad de los datos se administra mediante permisos y políticas Row Level Security (RLS), evitando operaciones de escritura no autorizadas.

## 🚀 Instalación y ejecución

### 1. Clonar el repositorio

```bash
git clone https://github.com/suarito29v2-coder/noticia.git
```

### 2. Abrir el proyecto

- Iniciar Android Studio.
- Seleccionar Open.
- Abrir la carpeta del proyecto.
- Configurar JDK 21.
- Instalar Android SDK API 36.
- Sincronizar las dependencias de Gradle.
- Configurar las credenciales de Supabase.

### 3. Ejecutar la aplicación

Seleccionar un emulador o dispositivo Android con conexión a Internet y presionar Run.

La aplicación inicia automáticamente en la sección de noticias. La barra de navegación inferior permite cambiar entre noticias, videos y revistas.

## 📦 Generación del APK

### Windows

```bash
.\gradlew.bat :app:assembleDebug
```

### Linux y macOS

```bash
./gradlew :app:assembleDebug
```

El APK generado se encuentra en:

```text
app/build/outputs/apk/debug/app-debug.apk
```

## 🏗️ Funcionamiento de la aplicación

La comunicación con Supabase se realiza mediante el SDK de Kotlin y la clase `PublicacionesRepository`.

Los registros recuperados se muestran mediante ListView y adaptadores personalizados basados en BaseAdapter y ViewHolder.

Glide permite cargar las imágenes desde Internet y mostrar un recurso local cuando ocurre un error.

Los enlaces de noticias, videos y revistas se abren mediante `Intent.ACTION_VIEW`.

Las consultas se ejecutan mediante corrutinas para evitar bloquear la interfaz principal de la aplicación.

## ✅ Validación del funcionamiento

| Prueba | Resultado reportado |
|--------|---------------------|
| Conexión con Supabase | Correcto |
| Consulta de noticias | Correcto |
| Consulta de videos | Correcto |
| Consulta de revistas | Correcto |
| Visualización de imágenes | Correcto |
| Adaptadores personalizados | Correcto |
| Apertura de enlaces externos | Correcto |
| Apertura de videos de YouTube | Correcto |
| Apertura de documentos PDF | Correcto |
| Mensaje sin conexión a Internet | Correcto |
| Recuperación de conexión | Correcto |
| Generación del APK | Completada con reutilización de BuildConfig |

Durante las pruebas reportadas en el emulador, cada sección recuperó diez registros de Supabase.

La aplicación también incorpora mensajes para informar al usuario cuando no existen registros disponibles o cuando ocurre un problema de conexión.

Durante la compilación se presentó un error de acceso a archivos de Javac. El empaquetado se completó reutilizando la clase BuildConfig generada.

## 🌐 Sitio web institucional

[Universidad Técnica Estatal de Quevedo](https://www.uteq.edu.ec/)

## 👨‍💻 Desarrollador

- **Estudiante:** Luis Israel Suárez Vera
- **Universidad:** Universidad Técnica Estatal de Quevedo
- **Carrera:** Ingeniería en Telemática
- **Asignatura:** Aplicaciones Móviles
- **Nivel:** Octavo semestre
- **Año:** 2026
- **País:** Ecuador

---

<p align="center">
  <b>Universidad Técnica Estatal de Quevedo</b>
</p>

<p align="center">
  💚 UTEQ 2026 💛
</p>

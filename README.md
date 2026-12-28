# Android nativo y realidad aumentada

**Tema:** Desarrollo nativo con Kotlin y realidad aumentada con ARCore.

## 1. Descripción del proyecto

Este repositorio contiene el desarrollo de dos aplicaciones Android independientes realizadas con Android Studio y Kotlin.

- **Aplicación nativa:** desarrollada utilizando Jetpack Compose, con una pantalla principal, campo de texto, botón interactivo y una segunda pantalla con navegación.
- **Aplicación de realidad aumentada:** basada en el proyecto oficial Hello AR de Google, utilizando ARCore para la detección de superficies y la colocación de modelos tridimensionales.

El objetivo es conocer el entorno de desarrollo nativo Android, implementar una aplicación básica y explorar las herramientas de realidad aumentada.

## 2. Estructura del repositorio

```text
Taller_01/
│
├── Aplicacion_Nativa/
│   ├── app/
│   ├── gradle/
│   ├── build.gradle.kts
│   ├── settings.gradle.kts
│   └── ...
│
├── Aplicacion_AR/
│   ├── app/
│   ├── gradle/
│   ├── build.gradle
│   ├── settings.gradle
│   └── ...
│
├── entregables/
│   ├── app-nativa.apk
│   └── app-ar.apk
│
├── evidencias/
│   ├── nativa_pantalla_principal.jpeg
│   ├── nativa_pantalla_segunda.jpeg
│   ├── nativa_compilacion_successfull.jpeg
│   ├── nativa_saludo.jpeg
│   ├── ar_cod_bienvenida.jpeg
│   ├── ar_cod_excepciones.jpeg
│   ├── ar_emulador_configuracion.jpeg
│   ├── ar_compilacion.jpeg
│   ├── ar_mensaje_error.jpeg
│   ├── ar_aplicacion_nativa.jpeg
│   ├── ar_fatal_exception.jpeg
│   └── ar_proyecto.jpeg
│
└── README.md
```

## 3. Herramientas y versiones utilizadas

| Herramienta | Versión o configuración |
|---|---|
| Sistema operativo | Windows 11 |
| Android Studio | Rabbit 1 (2026.2.1) |
| Lenguaje | Kotlin |
| JDK configurado para Gradle | JDK 21 |
| Interfaz nativa | Jetpack Compose |
| Realidad aumentada | Google ARCore |
| Sistema de compilación | Gradle Wrapper |
| Dispositivo de prueba | Emulador Android x86_64 |

Las versiones específicas de Kotlin, Gradle y las dependencias de cada aplicación se encuentran declaradas en sus respectivos archivos de configuración.

## 4. Aplicación nativa

### Tecnologías utilizadas

- Kotlin.
- Android Studio.
- Jetpack Compose.
- Material Design.
- Navegación entre pantallas.

### Funcionalidades implementadas

- Pantalla principal con nombre del estudiante e imagen.
- Campo de texto para ingresar información.
- Botón que ejecuta una acción visible.
- Segunda pantalla con contenido visual.
- Navegación para regresar a la pantalla principal.

### Instrucciones de ejecución

1. Abrir Android Studio.
2. Seleccionar Open.
3. Abrir la carpeta `Aplicacion_Nativa`.
4. Esperar la sincronización de Gradle.
5. Seleccionar un dispositivo Android o emulador.
6. Ejecutar el proyecto con Run.

### APK

El APK de depuración se encuentra en:

`entregables/app-nativa.apk`

## 5. Aplicación de realidad aumentada

### Tecnologías utilizadas

- Kotlin.
- Android Studio.
- Google ARCore SDK.
- Google Play Services for AR.
- OpenGL / SampleRender del ejemplo oficial.

### Proyecto de referencia

Se utilizó el proyecto oficial Hello AR de Google:

https://github.com/google-ar/arcore-android-sdk

Se trabajó específicamente con:

`samples/hello_ar_kotlin`

### Funcionalidad prevista

La experiencia Hello AR permite:

- Acceder a la cámara del dispositivo.
- Detectar superficies y planos del entorno.
- Identificar puntos de interacción.
- Colocar modelos tridimensionales sobre superficies detectadas.
- Mantener los objetos anclados a la posición seleccionada.

### Personalización realizada

Se modificó `HelloArActivity.kt` para:

- Mostrar un mensaje de bienvenida al iniciar la aplicación.
- Personalizar los mensajes de error de ARCore.
- Mostrar mensajes más claros cuando existen problemas de compatibilidad o acceso a la cámara.

Se conservaron las configuraciones originales de la sesión ARCore y el funcionamiento del renderizador.

### Instrucciones de ejecución

1. Abrir Android Studio.
2. Seleccionar Open.
3. Abrir la carpeta `Aplicacion_AR`.
4. Esperar la sincronización de Gradle.
5. Seleccionar un emulador o dispositivo compatible con ARCore.
6. Ejecutar el proyecto con Run.
7. Conceder el permiso de cámara cuando sea solicitado.

### APK

El APK de depuración se encuentra en:

`entregables/app-ar.apk`

**Estado de ejecución:** el proyecto sincronizó y compiló correctamente. Sin embargo, durante las pruebas en el emulador se presentó una excepción `FatalException` relacionada con la inicialización de la cámara virtual. Por esta razón no fue posible completar la detección de planos ni la colocación del modelo 3D.

Se adjuntan las evidencias de compilación y diagnóstico correspondientes.

## 6. Dificultades encontradas

Durante el desarrollo se presentaron las siguientes dificultades:

- Configuración inicial del entorno Android Studio y del JDK.
- Reconocimiento del dispositivo Android mediante ADB.
- Configuración del emulador para ejecutar el proyecto ARCore.
- Instalación de Google Play Services for AR en el emulador.
- Error `FatalException` al intentar inicializar la cámara virtual.
- Mensajes de Logcat relacionados con la ausencia de una cámara predeterminada y la creación del sistema de cámaras.

Se realizaron pruebas de configuración y reinstalación de los servicios ARCore. Aunque la compilación se completó correctamente, el problema de inicialización de cámara persistió.

Como alternativa de verificación, se conservaron las evidencias de compilación, configuración y diagnóstico, conforme a la indicación del taller para casos de incompatibilidad técnica.

## 7. Preguntas de reflexión

### 1. ¿Qué diferencias encontró entre el desarrollo nativo y Flutter e Ionic?

El desarrollo nativo utiliza herramientas y lenguajes específicos de Android, como Kotlin y Android Studio, permitiendo acceder directamente a las funciones del sistema operativo y sus APIs.

Flutter utiliza Dart y permite desarrollar interfaces multiplataforma mediante su propio sistema de widgets.

Ionic utiliza tecnologías web como HTML, CSS y JavaScript para crear aplicaciones móviles.

La principal diferencia es que el desarrollo nativo está orientado directamente a una plataforma, mientras que Flutter e Ionic facilitan compartir gran parte del código entre diferentes plataformas.

### 2. ¿Qué función cumplen Gradle y Android SDK?

Gradle es el sistema de automatización de compilación que administra las dependencias, configura el proyecto y genera los archivos ejecutables de la aplicación.

Android SDK proporciona las herramientas, bibliotecas y APIs necesarias para desarrollar, compilar, probar y ejecutar aplicaciones Android.

Ambos son fundamentales para construir y ejecutar correctamente un proyecto Android.

### 3. ¿Qué sensores utiliza una aplicación de realidad aumentada?

Una aplicación de realidad aumentada puede utilizar:

- Cámara: captura el entorno real.
- Acelerómetro: detecta cambios de movimiento y aceleración.
- Giroscopio: mide la orientación y rotación del dispositivo.
- Magnetómetro: permite obtener información de orientación respecto al campo magnético terrestre.

La combinación de estos sensores ayuda a interpretar el entorno y la posición del dispositivo.

### 4. ¿Qué función cumple ARCore?

ARCore es la plataforma de Google para desarrollar experiencias de realidad aumentada en Android.

Permite analizar el entorno mediante la cámara y los sensores, detectar superficies, estimar el movimiento del dispositivo y ubicar objetos virtuales en el espacio real.

### 5. ¿Qué aplicación empresarial podría desarrollar utilizando realidad aumentada?

Una aplicación para empresas inmobiliarias que permita visualizar muebles y elementos decorativos en espacios reales mediante realidad aumentada.

Los clientes podrían observar cómo quedarían los productos dentro de una habitación antes de comprarlos, facilitando la toma de decisiones y mejorando la experiencia de compra.

## 8. Evidencias del desarrollo

Las siguientes imágenes documentan la configuración, el desarrollo, la compilación y las pruebas realizadas en ambas aplicaciones.

### 8.1. Aplicación Android nativa

**Pantalla principal**

<img src="./evidencias/nativa_pantalla_principal.jpeg" width="450" alt="Pantalla principal de la aplicación nativa">

**Segunda pantalla**

<img src="./evidencias/nativa_pantalla_secundaria.jpeg" width="450" alt="Segunda pantalla de la aplicación nativa">

**Compilación exitosa**

<img src="./evidencias/nativa_compilacion_successful.jpeg" width="450" alt="Compilación exitosa de la aplicación nativa">

**Prueba del saludo**

<img src="./evidencias/nativa_saludo.jpeg" width="450" alt="Prueba del saludo en la aplicación nativa">

### 8.2. Aplicación de realidad aumentada con ARCore

**Código de personalización: mensaje de bienvenida**

<img src="./evidencias/ar_cod_bienvenida.jpeg" width="450" alt="Código del mensaje de bienvenida">

**Código de personalización: manejo de excepciones**

<img src="./evidencias/ar_cod_excepciones.jpeg" width="450" alt="Código de manejo de excepciones">

**Configuración del emulador**

<img src="./evidencias/ar_emulador_configuracion.jpeg" width="450" alt="Configuración del emulador">

**Compilación del proyecto ARCore**

<img src="./evidencias/ar_compilacion.jpeg" width="450" alt="Compilación del proyecto ARCore">

**Mensaje de error durante las pruebas**

<img src="./evidencias/ar_mensaje_error.jpeg" width="450" alt="Mensaje de error durante las pruebas">

**Registro de FatalException en Logcat**

<img src="./evidencias/ar_fatal_exception.jpeg" width="450" alt="Error FatalException de ARCore">

**Estructura del proyecto ARCore**

<img src="./evidencias/ar_proyecto.jpeg" width="450" alt="Estructura del proyecto ARCore">

### 8.3. Evidencia complementaria

**Captura adicional de la aplicación nativa**

<img src="./evidencias/ar_aplicacion_nativa.jpeg" width="450" alt="Evidencia adicional de la aplicación nativa">
---

**Nota:** La aplicación nativa fue desarrollada y ejecutada correctamente. El proyecto ARCore fue personalizado y compilado, pero su ejecución quedó limitada por el problema técnico documentado de inicialización de cámara en el emulador.

# ContadorApp

## Datos del proyecto
- **Nombre:** ContadorApp  
- **Autor/a:** Sara Alonso Perdomo  
- **Fecha:** 15/10/2025  
- **Versión de Android/Expo:** targetSdk 34 (Android Studio)  

## Tecnología elegida y por qué
- **Tecnología:** Jetpack Compose  
- **Justificación:** Compose permite construir interfaces de usuario de manera declarativa, rápida y con menos código comparado con XML tradicional, lo que facilita la gestión de estados, como en el contador de esta app.  

## Configuración del entorno y ejecución
1. Instalar **Android Studio** (versión recomendada con targetSdk 34).  
2. Clonar el repositorio o descargar el proyecto.  
3. Abrir el proyecto en Android Studio.  
4. Ejecutar un **emulador** o conectar un dispositivo físico con depuración USB activada.  
5. Presionar el botón **Run** (▶) para compilar y lanzar la app.  

## Estructura del proyecto
```bash
.
└── app/
    ├── manifests/
    ├── kotlin+java/
    │   └── com.example.appcontador_ut1/
    │       └── ui.theme/
    │           └── MainActivity.kt
    └── res/
        ├── drawable/
        ├── mipmap/
        ├── values/
        └── xml/
```

- **MainActivity.kt:** Contiene la interfaz y la lógica de los botones y contador.  
- **res/values:** Maneja recursos de la app como textos, colores y estilos.  

## Perfil de despliegue
- **Versión SDK:** 34  
- **Dispositivo/Emulador usado:** Emulador por defecto de Android Studio  
- **Resolución/Densidad:** 1080x2340, xxhdpi (predeterminado)  

## Funcionamiento de la app
La app es un contador simple:  
- Muestra un **contador numérico** en pantalla.  
- Debajo del contador hay **tres botones**:  
  - `+` para incrementar el valor.  
  - `-` para decrementar el valor.  
  - `Reset` para reiniciar el contador a cero.  
- Al alcanzar el valor **10**, la app muestra un **mensaje de "Meta alcanzada"**.
  
![Demostración](demostración.gif)

## Conclusión y limitaciones
- **Aprendizaje:**  
  - Manejo de estados en Compose.  
  - Interacción básica con botones y lógica condicional.  
  - Configuración de un proyecto Android con Compose desde cero.  
- **Limitaciones/Retos:**  
  - La app no maneja persistencia de datos al cerrar la app.  
  - Posibles diferencias de visualización en distintas resoluciones.  
  - Aprender la sintaxis y el flujo de Compose requirió práctica.  

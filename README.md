# 📱 Conversor de Unidades

Aplicación nativa para Android desarrollada como proyecto para la asignatura de **Programación Multimedia y Dispositivos Móviles**. 

Esta aplicación permite realizar conversiones rápidas y precisas entre diferentes unidades de medida (Longitud, Peso y Temperatura), con una interfaz personalizada y funcionalidades de persistencia de datos.

## 🚀 Características Principales

*   **Multiconversión:**
    *   📏 **Longitud:** Metros (m) ↔ Kilómetros (Km).
    *   ⚖️ **Peso:** Gramos (gr) ↔ Kilogramos (Kg).
    *   🌡️ **Temperatura:** Celsius (ºC) ↔ Fahrenheit (ºF).
*   **Interfaz Personalizada:** Diseño único con paleta de colores Amarillo/Negro y componentes estilizados (CheckBox y RadioButtons personalizados).
*   **Control de Precisión:** Opción mediante `CheckBox` para mostrar el resultado con decimales o redondeado.
*   **Persistencia de Datos:** Uso de `SharedPreferences` para guardar y recuperar el último cálculo realizado incluso después de cerrar la app.
*   **Validaciones:** Control de errores para campos vacíos o formatos incorrectos.

## 📸 Capturas de Pantalla

| Pantalla Principal | Ejemplo de Conversión |
|:------------------:|:---------------------:|
| ![Pantalla de Inicio](capturas/inicio.png) | ![Ejemplo de Conversión](capturas/conversion.png) |


## 🛠️ Tecnologías Utilizadas

*   **Lenguaje:** Java
*   **IDE:** Android Studio
*   **UI:** XML (ConstraintLayout, LinearLayout, TableLayout)
*   **Componentes:** Spinner, RadioGroup, CheckBox, SharedPreferences.
*   **Diseño:** Material Design 3 con estilos personalizados en `themes.xml`.

## 📋 Requisitos del Proyecto Cumplidos

- [x] Interfaz de usuario con EditText, RadioButton y TextView.
- [x] Operaciones de conversión automáticas.
- [x] Botones funcionales: Calcular, Borrar, Guardar, Mostrar.
- [x] Manejo de errores y validaciones.
- [x] Creación de colores y estilos propios.
- [x] Uso de SharedPreferences para persistencia.
- [x] Icono de aplicación personalizado.

## 👤 Autor

Desarrollado por **Luismi**
*Técnico Superior Desarrollo de Aplicaciones Multiplataforma*

# Práctica de aplicación de estándares de codificación en Java.

## Parte II: Revisión de estándares de codificación

### Actividad 1. Identificación de errores (`src/producto.java`)

| N | Error encontrado | Corrección propuesta |
| --- | --- | --- |
| 1 | **Nombre de clase y archivo (`producto` / `producto.java`):** inicia con minúscula en lugar de seguir la convención `UpperCamelCase`. | Renombrar la clase a `Producto` y el archivo a `Producto.java`. |
| 2 | **Encapsulamiento (`public` en atributos):** los atributos `CODIGO`, `Nombre` y `Precio` son públicos, permitiendo modificar directamente el estado interno del objeto sin validación. | Declarar los atributos como `private` y proporcionar métodos `getter` y `setter` con validaciones. |
| 3 | **Nombre de variable en mayúsculas (`CODIGO`):** utiliza `UPPER_SNAKE_CASE`, formato reservado únicamente para constantes (`static final`), cuando es un atributo de instancia. | Renombrar el atributo en `lowerCamelCase` como `codigo`. |
| 4 | **Nombres de variables con mayúscula inicial (`Nombre`, `Precio`):** no respetan la convención `lowerCamelCase` para nombres de atributos. | Renombrar los atributos a `nombre` y `precio`. |
| 5 | **Nombre de método con mayúscula inicial (`Mostrar()`):** los métodos deben iniciar en minúscula (`lowerCamelCase`) y describir claramente la acción que realizan. | Renombrar el método a `mostrarInformacion()` (o `mostrar()`). |
| 6 | **Sangría inexistente:** todas las líneas dentro de la clase, el constructor y el método están alineadas a la columna cero, lo que dificulta distinguir bloques y niveles de anidación. | Aplicar sangría uniforme de 2 espacios por nivel de bloque según el estándar de Google (o 4 espacios según la convención clásica de Java). |
| 7 | **Formato en llaves de apertura (`producto{`, `p){`, `Mostrar(){`):** falta un espacio en blanco antes de la llave de apertura `{` en las declaraciones de clase, constructor y método. | Colocar un espacio antes de cada `{`: `public class Producto {`, `double precio) {`, `mostrarInformacion() {`. |
| 8 | **Formato en separadores y operadores (`String c,String n,double p` y `CODIGO=c;`):** faltan espacios después de las comas en los parámetros y alrededor del operador de asignación `=`. | Agregar espacios adecuados: `String codigo, String nombre, double precio` y `this.codigo = codigo;`. |
| 9 | **Legibilidad de parámetros del constructor (`c`, `n`, `p`):** se utilizan identificadores de una sola letra que no comunican su significado por sí mismos. | Usar nombres descriptivos (`codigo`, `nombre`, `precio`) y asignarlos mediante `this`. |
| 10 | **Legibilidad y documentación incompleta:** falta la declaración de paquete (`package`), documentación Javadoc en la clase y métodos públicos, y el método `Mostrar()` imprime únicamente el código sin etiquetas ni los demás datos del producto. | Organizar la clase dentro de un paquete (`com.tienda.model`), documentar con Javadoc e imprimir todos los atributos con formato claro y legible. |

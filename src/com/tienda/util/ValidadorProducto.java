package com.tienda.util;

/**
 * Utilidad con métodos de validación para los atributos de un producto.
 */
public final class ValidadorProducto {

  private ValidadorProducto() {
    // Clase de utilidad; no debe instanciarse.
  }

  /**
   * Valida que una cadena de texto no sea nula ni esté vacía o compuesta solo por espacios.
   *
   * @param valor texto a validar
   * @param nombreCampo nombre descriptivo del campo para el mensaje de error
   * @return la cadena sin espacios al inicio ni al final
   * @throws IllegalArgumentException si {@code valor} es nulo o está en blanco
   */
  public static String validarTextoNoVacio(String valor, String nombreCampo) {
    if (valor == null || valor.isBlank()) {
      throw new IllegalArgumentException(
          "El campo '" + nombreCampo + "' no puede ser nulo ni estar vacío.");
    }
    return valor.trim();
  }

  /**
   * Valida que el precio sea un número finito y estrictamente positivo.
   *
   * @param precio valor del precio a validar
   * @throws IllegalArgumentException si {@code precio} es menor o igual a cero o no es finito
   */
  public static void validarPrecioPositivo(double precio) {
    if (!Double.isFinite(precio) || precio <= 0) {
      throw new IllegalArgumentException(
          "El precio debe ser un valor positivo mayor que cero.");
    }
  }

  /**
   * Valida que la existencia sea estrictamente positiva.
   *
   * @param existencia cantidad en inventario a validar
   * @throws IllegalArgumentException si {@code existencia} es menor o igual a cero
   */
  public static void validarExistenciaPositiva(int existencia) {
    if (existencia <= 0) {
      throw new IllegalArgumentException(
          "La existencia debe ser un número entero positivo mayor que cero.");
    }
  }
}

package com.tienda.model;

import com.tienda.util.ValidadorProducto;
import java.util.Locale;

/**
 * Representa un producto disponible en la tienda.
 */
public class Producto {

  private String codigo;
  private String nombre;
  private double precio;
  private int existencia;

  /**
   * Crea una nueva instancia de {@code Producto} validando todos sus atributos.
   *
   * @param codigo identificador único del producto
   * @param nombre nombre descriptivo del producto
   * @param precio precio unitario del producto (debe ser positivo)
   * @param existencia cantidad disponible en inventario (debe ser positiva)
   * @throws IllegalArgumentException si algún parámetro no cumple las validaciones
   */
  public Producto(String codigo, String nombre, double precio, int existencia) {
    setCodigo(codigo);
    setNombre(nombre);
    setPrecio(precio);
    setExistencia(existencia);
  }

  /**
   * Obtiene el código identificador del producto.
   *
   * @return código del producto
   */
  public String getCodigo() {
    return codigo;
  }

  /**
   * Establece el código identificador del producto.
   *
   * @param codigo nuevo código del producto
   * @throws IllegalArgumentException si el código es nulo o está en blanco
   */
  public void setCodigo(String codigo) {
    this.codigo = ValidadorProducto.validarTextoNoVacio(codigo, "codigo");
  }

  /**
   * Obtiene el nombre del producto.
   *
   * @return nombre del producto
   */
  public String getNombre() {
    return nombre;
  }

  /**
   * Establece el nombre del producto.
   *
   * @param nombre nuevo nombre del producto
   * @throws IllegalArgumentException si el nombre es nulo o está en blanco
   */
  public void setNombre(String nombre) {
    this.nombre = ValidadorProducto.validarTextoNoVacio(nombre, "nombre");
  }

  /**
   * Obtiene el precio unitario del producto.
   *
   * @return precio del producto
   */
  public double getPrecio() {
    return precio;
  }

  /**
   * Establece el precio unitario del producto.
   *
   * @param precio nuevo precio del producto (debe ser mayor que cero)
   * @throws IllegalArgumentException si el precio no es positivo
   */
  public void setPrecio(double precio) {
    ValidadorProducto.validarPrecioPositivo(precio);
    this.precio = precio;
  }

  /**
   * Obtiene la existencia disponible del producto.
   *
   * @return cantidad disponible en inventario
   */
  public int getExistencia() {
    return existencia;
  }

  /**
   * Establece la existencia disponible del producto.
   *
   * @param existencia nueva cantidad disponible (debe ser mayor que cero)
   * @throws IllegalArgumentException si la existencia no es positiva
   */
  public void setExistencia(int existencia) {
    ValidadorProducto.validarExistenciaPositiva(existencia);
    this.existencia = existencia;
  }

  /**
   * Imprime en la salida estándar la información detallada del producto.
   */
  public void mostrarInformacion() {
    System.out.println("Código: " + codigo);
    System.out.println("Nombre: " + nombre);
    System.out.printf(Locale.US, "Precio: $%.2f%n", precio);
    System.out.println("Existencia: " + existencia);
  }
}

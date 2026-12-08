package com.tienda.app;

import com.tienda.model.Producto;
import java.util.ArrayList;
import java.util.List;

/**
 * Aplicación principal para administrar y mostrar productos de la tienda.
 */
public final class TiendaApp {

  private TiendaApp() {
    // Clase principal; no debe instanciarse.
  }

  /**
   * Punto de entrada de la aplicación. Crea tres productos de ejemplo, los almacena en un
   * {@link ArrayList} y muestra su información en la salida estándar.
   *
   * @param args argumentos de línea de comandos (no utilizados)
   */
  public static void main(String[] args) {
    List<Producto> productos = new ArrayList<>();
    productos.add(new Producto("P001", "Laptop", 15000.00, 10));
    productos.add(new Producto("P002", "Mouse", 350.00, 25));
    productos.add(new Producto("P003", "Teclado", 850.00, 15));

    for (int i = 0; i < productos.size(); i++) {
      productos.get(i).mostrarInformacion();
      if (i < productos.size() - 1) {
        System.out.println();
      }
    }
  }
}

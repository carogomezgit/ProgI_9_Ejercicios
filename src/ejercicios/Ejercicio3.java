package ejercicios;

import java.util.Scanner;
import java.util.logging.Logger;

public class Ejercicio3 {
  /** Ejercicio 3: Simular un inventario de productos (usar un array para nombres y otro para cantidades).
   * Funciones para:
   * agregarProducto() (nombre y cantidad).
   * buscarProducto() (por nombre).
   * actualizarStock() (incrementar/disminuir).
   * mostrarInventario().
   * Validar que no se repitan productos (usar condicionales).
   */

  public static final Logger log =
      Logger.getLogger(Ejercicio3.class.getName());

  public static final Scanner sc = new Scanner(System.in);

  public static void main(String[] args) {
    // array para nombres de producto y cantidad
    String[] nomProducto = new String[5];
    int[] cantidad = new int[5];

    agregarProducto(nomProducto, cantidad);
    buscarProducto(nomProducto);
    mostrarInventario(nomProducto, cantidad);
    actualizarStock(nomProducto, cantidad);
    mostrarInventario(nomProducto, cantidad);
  }

  // funcion para agregar productos y evitar repitentes
  public static void agregarProducto(String[] nomProducto, int[] cantidad) {
    for (int i = 0; i < nomProducto.length; i++) {
      log.info("Ingresa el nombre del producto:");
      String nombre = sc.nextLine();

      if (productoRegistrado(nomProducto, nombre)) {
        log.info("El producto ya esta registrado");
        i--;
        continue;
      }
      nomProducto[i] = nombre;

      log.info("Ingresa la cantidad stock del producto:");
      cantidad[i] = sc.nextInt();
      sc.nextLine();
    }
  }

  // funcion para verificar si el producto ya existe
  public static boolean productoRegistrado(String[] nomProducto, String nombre) {
    for (String prod : nomProducto) {
      if (nombre.equalsIgnoreCase(prod)) {
        return true;
      }
    }
    return false;
  }

  // funcion para buscar un producto y su stock
  public static void buscarProducto(String[] nomProducto) {
    log.info("Ingrese el nombre del producto a buscar:");
    String busquedaProducto = sc.nextLine();
    boolean registrado = false;

    for (String nombre : nomProducto) {
      if (busquedaProducto.equalsIgnoreCase(nombre)) {
        log.info("El producto " + busquedaProducto + " se encuentra en stock.");
        registrado = true;
        break;
      }
    }
    if (!registrado) {
      log.info("El producto " + busquedaProducto + " no se encuentra en stock.");
    }
  }

  // funcion para actualizar cantidad stock
  public static void actualizarStock(String[] nomProducto, int[] cantidad) {
    log.info("Ingrese el nombre del producto a actualizar:");
    String listaProductos = sc.nextLine();

    boolean encontrado = false;
    for (int i = 0; i < nomProducto.length; i++) {
      if (listaProductos.equalsIgnoreCase(nomProducto[i])) {
        log.info("Producto encontrado: " + nomProducto[i] + " Stock actual: " + cantidad[i]);
        log.info("Ingrese la nueva cantidad:");
        int nuevaCantidad = sc.nextInt();
        cantidad[i] = nuevaCantidad;
        log.info("Se actualizo el stock.");
        encontrado = true;
        break;
      }
    }
    if (!encontrado) {
      log.info("El producto no fue encontrado en el inventario.");
    }
  }

  // funcion para mostrar el inventario
  public static void mostrarInventario(String[] nomProducto, int[] cantidad) {
    for (int i = 0; i < nomProducto.length; i++) {
      log.info("Producto: " + nomProducto[i] + "\nCantidad: " + cantidad[i]);
    }
  }
}
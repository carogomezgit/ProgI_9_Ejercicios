package ejercicios;

import java.util.Arrays;
import java.util.Scanner;
import java.util.logging.Logger;

public class Ejercicio2 {

  /** Ejercicio 2: Generar un array con números aleatorios (entre 1 y 100)
   * y permitir al usuario buscar un número en él.
   * Función para generar el array con números aleatorios (generarArray()).
   * Función para buscar un número y devolver su posición (buscarNumero()).
   * Función para ordenar el array (ordenarArray()).
   * Función para mostrar el array (mostrarArray()).
   */

  public static final Logger log =
      Logger.getLogger(Ejercicio2.class.getName());

  public static final Scanner sc = new Scanner(System.in);

  public static void main(String[] args) {
    log.info("Ingrese la cantidad de numeros del array:");
    int numArray = ingresarDato();
    int[] randomArray = new int[numArray];

    generarArray(randomArray);
    log.info("Array aleatorio:\n");
    mostrarArray(randomArray);

    log.info("Ingresa un número para buscar:\n");
    int numBusqueda = ingresarDato();
    int posicion = buscarNumero(randomArray, numBusqueda);
    if (posicion != -1) {
      log.info("El número " + numBusqueda + " se encuentra en la posición: " + posicion);
    } else {
      log.warning("El número " + numBusqueda + " no se encuentra en el array.");
    }

    ordenarArray(randomArray);
    log.info("Array ordenado:\n");
    mostrarArray(randomArray);
  }

  // funcion para ingresar datos
  public static int ingresarDato(){
    return sc.nextInt();
  }


  // funcion para generar array con numeros aleatorios
  public static void generarArray(int[] randomArray) {
    for (int i = 0; i < randomArray.length; i++) {
      randomArray[i] = (int) (Math.random() * 100 + 1);
    }
  }

  // funcion para buscar un numero y devolver su posicion
  public static int buscarNumero(int[] randomArray, int numUsuario) {
    for (int i = 0; i < randomArray.length; i++) {
      if (numUsuario == randomArray[i]) {
        return i;
      }
    }
    return -1;
  }

  // funcion para ordenar el array
  public static void ordenarArray(int[] randomArray){
    Arrays.sort(randomArray);
  }

  // funcion para mostrar el array
  public static void mostrarArray(int[] array){
    log.info(Arrays.toString(array));
  }
}

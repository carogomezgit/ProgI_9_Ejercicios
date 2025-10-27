package ejercicios;

import java.util.Scanner;
import java.util.logging.Logger;

public class Ejercicio1 {
  /** Ejercicio 1: Crear un programa que permita ingresar las notas de estudiantes y calcule:
   * El promedio de notas.
   * La nota más alta.
   * La nota más baja.
   * Cantidad de aprobados (nota ≥ 6).
   * Usar un array para almacenar las notas.
   * Funciones para cada cálculo (calcularPromedio(), encontrarMaxima(), etc.).
   * Validar que las notas estén entre 0 y 10
   */

  public static final Logger log =
      Logger.getLogger(Ejercicio1.class.getName());

  public static final Scanner sc = new Scanner(System.in);

  public static void main(String[] args) {
    log.info("¿Cuantas notas?");
    int cantNotas = sc.nextInt();
    int[] notas = new int[cantNotas];

    cargarNotasEnArray(notas);
    mostrarNotas(notas);
    log.info("La nota más alta es " + encontrarElMayor(notas));
    log.info("La nota más baja es " + encontrarElMenor(notas));
    log.info("El promedio es " + calcularPromedio(notas));
    log.info("La cantidad de estudiantes que aprobaron: " + contarAprobados(notas));
  }


  // funcion para ingresar y validar notas
  public static int ingresarNro(String mensaje) {
    int nota;
    do {
      log.info(mensaje);
      nota = sc.nextInt();
      if (nota < 0 || nota > 10) {
        log.warning("La nota debe ser entre 0 y 10.");
      }
    } while (nota < 0 || nota > 10);
    return nota;
  }

  public static void cargarNotasEnArray(int[] notas) {
    for (int i = 0; i < notas.length; i++) {
      notas[i] = ingresarNro("Ingrese la nota del estudiante " + (i + 1));
    }
  }

  // funcion para mostrar notas
  public static void mostrarNotas(int[] nota){
    for(int i = 0; i < nota.length; i++){
      log.info("La nota N°" + (i+1) + " es " + nota[i]);
    }
  }

  // funcion para calcular promedio
  public static double calcularPromedio(int[] notas){
    double sumaNotas = 0;
    for (int nota : notas) {
      sumaNotas += nota;
    }
    return sumaNotas / notas.length;
  }

  //funcion para determinar la nota mas alta y baja
  public static double encontrarElMayor(int[] notas){
    int mayor = notas[0];
    for(int i = 0; i < notas.length; i++){
      mayor = (notas[i]>mayor)? notas[i]: mayor;
    }
    return mayor;
  }
  public static double encontrarElMenor(int[] notas) {
    int menor = notas[0];
    for (int i = 0; i < notas.length; i++) {
      menor = (notas[i] <= menor) ? notas[i] : menor;
    }
    return menor;
  }

  // funcion para contar la cantidad de aprobados
  public static int contarAprobados(int[] notas){
    int aprobados = 0;
    for (int i = 0; i < notas.length; i++){
      if(notas[i] >= 6)
        aprobados++;
    }
    return aprobados;
  }
}
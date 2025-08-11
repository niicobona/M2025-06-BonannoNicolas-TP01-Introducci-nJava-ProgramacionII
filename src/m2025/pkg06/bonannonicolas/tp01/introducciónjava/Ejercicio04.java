
package m2025.pkg06.bonannonicolas.tp01.introducciónjava;

import java.util.Scanner;


public class Ejercicio04 {
        public static void main(String[] args) {
       Scanner input = new Scanner(System.in);
       String nombre;
       int edad;
       
        System.out.println("Ingrese su nombre: ");
        nombre = input.nextLine();
        System.out.println("Ingrese su edad: ");
        edad = Integer.parseInt(input.nextLine());
        System.out.println("El Usuario se llama  " + nombre + " y tiene " + edad + " años");
  
    }   
}

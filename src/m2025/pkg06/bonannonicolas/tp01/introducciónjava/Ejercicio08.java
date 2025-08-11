
package m2025.pkg06.bonannonicolas.tp01.introducciónjava;

import java.util.Scanner;


public class Ejercicio08 {
      public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int num1, num2;
        double resultado;
        
        System.out.println("Ingrese el primer numero entero: ");
        num1 = Integer.parseInt(input.nextLine());
        System.out.println("Ingrese el segundo numero entero: ");
        num2 = Integer.parseInt(input.nextLine());
        
        resultado = (double)num1 / num2;
        System.out.println(resultado);
        
        
    }  
}

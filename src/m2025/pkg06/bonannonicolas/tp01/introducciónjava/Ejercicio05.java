
package m2025.pkg06.bonannonicolas.tp01.introducciónjava;

import java.util.Scanner;


public class Ejercicio05 {
      public static void main(String[] args) {
       Scanner input   = new Scanner (System.in);
       int num1, num2, suma, resta, multiplicacion, division;
       
        System.out.println("Ingrese el primer numero: ");
        num1 = Integer.parseInt(input.nextLine());
        System.out.println("Ingrese el segundo numero: ");
        num2 = Integer.parseInt(input.nextLine());
        
        suma = num1 + num2;
        resta = num1 - num2;
        multiplicacion = num1 * num2;
        division = num1 / num2; 
        
        System.out.println("Operaciones: \nsuma: "+ suma + "\n" + "resta: " + resta + "\n" + "multiplicacion: " + multiplicacion + "\n" +"division: " + division  );
        
       
    }  
}

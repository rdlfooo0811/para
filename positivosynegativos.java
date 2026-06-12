package para;

import java.util.Scanner;

public class positivosynegativos {
     public static void main(String[] args) {
    Scanner escribir= new Scanner(System.in);

        int numero;
        int positivo=0;
        int negativo=0;

        for (int i = 1; i <= 10; i++) {
            System.out.print("Ingrese el número " + i + ": ");
            numero = escribir.nextInt();

            if (numero > 0) {
                 positivo++;
            }else if (numero < 0){
                negativo++;
            }
        }

        System.out.println("El número positivo es: " + positivo);
        System.out.println("El número negativo es: " + negativo);
     }
}

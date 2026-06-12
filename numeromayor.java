package para;

import java.util.Scanner;

public class numeromayor {
     public static void main(String[] args) {
    Scanner entrada = new Scanner(System.in);

        int numero;
        int mayor = 0;

        for (int i = 1; i <= 10; i++) {
            System.out.print("Ingrese el número " + i + ": ");
            numero = entrada.nextInt();

            if (numero > mayor) {
                mayor = numero;
            }
        }

        System.out.println("El número mayor es: " + mayor);

        
}
}

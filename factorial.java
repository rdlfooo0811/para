import java.util.Scanner;

public class factorial {
    public static void main(String[] args) {
        Scanner escribir = new Scanner(System.in);

        int numero=0;
        int factorial = 1;

        System.out.print("Ingrese un número: ");
        numero = escribir.nextInt();

        for (int i = 1; i <= numero; i++) {
            factorial = factorial * i;
        }

        System.out.println(numero + "! = " + factorial);
    }
}

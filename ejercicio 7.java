import java.util.Scanner;

public class AnalizadorCifras {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Ingrese un entero positivo: ");
        long n = sc.nextLong();

        int pares = 0;
        int impares = 0;
        int mayor = 0;
        long temp = n;

        while (temp > 0) {
            int digito = (int) (temp % 10);

            if (digito % 2 == 0) {
                pares++;
            } else {
                impares++;
            }

            if (digito > mayor) {
                mayor = digito;
            }

            temp /= 10;
        }

        System.out.println("Dígitos pares: " + pares + " | Dígitos impares: " + impares + " | Dígito mayor: " + mayor);

        sc.close();
    }
}
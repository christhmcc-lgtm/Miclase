import java.util.Scanner;

public class ConjeturaCollatz {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        long n;

        do {
            System.out.print("Número inicial (> 1): ");
            n = sc.nextLong();
        } while (n <= 1);

        int pasos = 0;
        System.out.print("Secuencia: " + n);

        while (n != 1) {
            if (n % 2 == 0) {
                n = n / 2;
            } else {
                n = n * 3 + 1;
            }
            pasos++;
            System.out.print(" -> " + n);
        }

        System.out.println();
        System.out.println("Total de pasos: " + pasos);

        sc.close();
    }
}
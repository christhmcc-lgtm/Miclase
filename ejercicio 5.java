import java.util.Scanner;

public class FibonacciPares {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n;

        do {
            System.out.print("Cantidad de términos (N >= 2): ");
            n = sc.nextInt();
        } while (n < 2);

        long a = 0;
        long b = 1;
        long sumaPares = 0;

        System.out.print("Serie: ");

        for (int i = 1; i <= n; i++) {
            System.out.print(a + " ");
            if (a % 2 == 0) {
                sumaPares += a;
            }
            long siguiente = a + b;
            a = b;
            b = siguiente;
        }

        System.out.println();
        System.out.println("Suma de términos pares: " + sumaPares);

        sc.close();
    }
}
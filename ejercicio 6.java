import java.util.Scanner;

public class EuclidesMcd {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Primer número: ");
        int a = sc.nextInt();

        System.out.print("Segundo número: ");
        int b = sc.nextInt();

        while (b != 0) {
            int residuo = a % b;
            a = b;
            b = residuo;
        }

        System.out.println("El Máximo Común Divisor (MCD) es: " + a);

        sc.close();
    }
}
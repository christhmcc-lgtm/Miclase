import java.util.Locale;
import java.util.Scanner;

public class CajaRegistradora {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in).useLocale(Locale.US);

        double subtotal = 0.0;
        System.out.print("Precio producto (0 para salir): ");
        double precio = sc.nextDouble();

        while (precio != 0) {
            System.out.print("Cantidad: ");
            int cantidad = sc.nextInt();

            subtotal += precio * cantidad;

            System.out.print("Precio producto (0 para salir): ");
            precio = sc.nextDouble();
        }

        double descuento = (subtotal > 200.0) ? (subtotal * 0.10) : 0.0;
        double totalPagar = subtotal - descuento;

        System.out.printf(Locale.US, "Subtotal: S/ %.2f | Descuento (10%%): S/ %.2f | Total a pagar: S/ %.2f%n",
                subtotal, descuento, totalPagar);

        sc.close();
    }
}
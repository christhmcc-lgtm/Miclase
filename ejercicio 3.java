import java.util.Locale;
import java.util.Scanner;

public class EstadisticaSalon {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in).useLocale(Locale.US);

        System.out.print("Cantidad de estudiantes: ");
        int n = sc.nextInt();

        double sumaNotas = 0.0;
        double mayor = -1.0;
        double menor = 21.0;
        int aprobados = 0;

        for (int i = 1; i <= n; i++) {
            System.out.print("Nota estudiante " + i + ": ");
            double nota = sc.nextDouble();

            sumaNotas += nota;
            if (nota > mayor) {
                mayor = nota;
            }
            if (nota < menor) {
                menor = nota;
            }
            if (nota >= 10.5) {
                aprobados++;
            }
        }

        double promedio = (n > 0) ? (sumaNotas / n) : 0.0;
        double porcentajeAprobados = (n > 0) ? ((aprobados * 100.0) / n) : 0.0;

        System.out.printf(Locale.US, "Promedio: %.2f | Mayor: %.2f | Menor: %.2f | Aprobados: %.1f%%%n",
                promedio, mayor, menor, porcentajeAprobados);

        sc.close();
    }
}
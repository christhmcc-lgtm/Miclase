import java.util.Scanner;

public class SerieAlternada {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Ingrese la cantidad de términos (N): ");
        int n = sc.nextInt();

        long suma = 0;
        String desarrollo = "";

        for (int i = 1; i <= n; i++) {
            long cuadrado = (long) i * i;
            if (i % 2 != 0) {
                suma += cuadrado;
                desarrollo += "+" + cuadrado;
            } else {
                suma -= cuadrado;
                desarrollo += "-" + cuadrado;
            }
        }

        System.out.println("Desarrollo: " + desarrollo);
        System.out.println("Resultado total de la serie: " + suma);

        sc.close();
    }
}
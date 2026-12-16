public class AnalizadorDivisores {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n;

        do {
            System.out.print("Ingrese un número entero (> 1): ");
            n = sc.nextInt();
        } while (n <= 1);

        int contadorDivisores = 0;
        System.out.print("Divisores de " + n + ": ");

        for (int i = 1; i <= n; i++) {
            if (n % i == 0) {
                System.out.print(i + " ");
                contadorDivisores++;
            }
        }

        String clasificacion = (contadorDivisores == 2) ? "Número primo" : "Número compuesto";
        System.out.println();
        System.out.println("Total de divisores: " + contadorDivisores + " | Clasificación: " + clasificacion);

        sc.close();
    }
}
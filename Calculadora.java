import java.util.Scanner;

public class Calculadora {

    static double sumar(double a, double b) {
        return a + b;
    }

    static double restar(double a, double b) {
        return a - b;
    }

    static double multiplicar(double a, double b) {
        return a * b;
    }

    static double dividir(double a, double b) {
        if (b == 0) {
            System.out.println("Error: no se puede dividir entre cero.");
            return Double.NaN;
        }
        return a / b;
    }

    static double potencia(double base, double exponente) {
        return Math.pow(base, exponente);
    }

    static double raizCuadrada(double n) {
        if (n < 0) {
            System.out.println("Error: raiz de numero negativo no existe.");
            return Double.NaN;
        }
        return Math.sqrt(n);
    }

    static double logaritmoNatural(double n) {
        if (n <= 0) {
            System.out.println("Error: el logaritmo solo aplica a numeros positivos.");
            return Double.NaN;
        }
        return Math.log(n);
    }

    static double logaritmoBase10(double n) {
        if (n <= 0) {
            System.out.println("Error: el logaritmo solo aplica a numeros positivos.");
            return Double.NaN;
        }
        return Math.log10(n);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int opcion;

        do {
            System.out.println("CALCULADORA");
            System.out.println("1. Sumar");
            System.out.println("2. Restar");
            System.out.println("3. Multiplicar");
            System.out.println("4. Dividir");
            System.out.println("5. Potencia");
            System.out.println("6. Raiz cuadrada");
            System.out.println("7. Logaritmo natural (ln)");
            System.out.println("8. Logaritmo base 10 (log)");
            System.out.println("0. Salir");
            System.out.println("------------------------");
            System.out.print("Elige una opcion: ");
            opcion = sc.nextInt();

            if (opcion >= 1 && opcion <= 4) {
                System.out.print("Primer numero: ");
                double a = sc.nextDouble();
                System.out.print("Segundo numero: ");
                double b = sc.nextDouble();

                double resultado = switch (opcion) {
                    case 1 -> sumar(a, b);
                    case 2 -> restar(a, b);
                    case 3 -> multiplicar(a, b);
                    case 4 -> dividir(a, b);
                    default -> 0;
                };

                if (!Double.isNaN(resultado))
                    System.out.printf("Resultado: %.4f%n", resultado);

            } else if (opcion == 5) {
                System.out.print("Base: ");
                double base = sc.nextDouble();
                System.out.print("Exponente: ");
                double exp = sc.nextDouble();
                System.out.printf("Resultado: %.4f%n", potencia(base, exp));

            } else if (opcion >= 6 && opcion <= 8) {
                System.out.print("Numero: ");
                double n = sc.nextDouble();

                double resultado = switch (opcion) {
                    case 6 -> raizCuadrada(n);
                    case 7 -> logaritmoNatural(n);
                    case 8 -> logaritmoBase10(n);
                    default -> 0;
                };

                if (!Double.isNaN(resultado))
                    System.out.printf("Resultado: %.4f%n", resultado);

            } else if (opcion != 0) {
                System.out.println("Opcion no valida. Intenta de nuevo.");
            }

        } while (opcion != 0);

        System.out.println("chao");
        sc.close();
    }
}
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        System.out.println("=== Actividad 4: Sistema de Conversion de Monedas ===");
        System.out.println("Monedas soportadas: USD, EUR, GBP, JPY, MXN\n");

        Scanner scanner = new Scanner(System.in);
        Conversor conversor = new Conversor();

        System.out.print("Moneda de origen    : ");
        String origen = scanner.nextLine().trim();

        System.out.print("Moneda destino      : ");
        String destino = scanner.nextLine().trim();

        System.out.print("Cantidad a convertir: ");
        String cantidadStr = scanner.nextLine().trim();

        double cantidad = 0;
        try {
            cantidad = Double.parseDouble(cantidadStr);
            if (cantidad < 0) {
                System.out.println("La cantidad no puede ser negativa.");
                scanner.close();
                return;
            }
        } catch (NumberFormatException e) {
            System.out.println("Cantidad invalida: " + cantidadStr + " no es un numero valido.");
            scanner.close();
            return;
        }

        try {
            double resultado = conversor.convertir(origen, destino, cantidad);
            int parteEntera = (int) resultado;
            double parteDecimal = resultado - parteEntera;

            System.out.println("\nResultado:");
            System.out.printf("%.2f %s = %.2f %s%n", cantidad, origen.toUpperCase(), resultado, destino.toUpperCase());
            System.out.println("Parte entera  : " + parteEntera);
            System.out.printf("Parte decimal : %.2f%n", parteDecimal);
        } catch (MonedaNoSoportadaException e) {
            System.out.println("Error: " + e.getMessage());
        } finally {
            System.out.println("\nPrograma finalizado.");
            scanner.close();
        }
    }
}
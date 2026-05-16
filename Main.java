import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ExcepcionBasico calc = new ExcepcionBasico();

        System.out.println("=== Actividad 1: Manejo de Excepciones Básico ===");
        System.out.print("Ingresa un número entero: ");

        String entrada = scanner.nextLine();

        try {

            int numero = Integer.parseInt(entrada);
            double resultado = calc.dividirCien(numero);
            System.out.println("Resultado: " + resultado);

        } catch (NumberFormatException e) {
            System.out.println("Debe ingresar un número válido.");

        } catch (ArithmeticException e) {
            System.out.println("No se puede dividir por cero.");

        } finally {
            System.out.println("Programa finalizado correctamente.");
            scanner.close();
        }
    }
}
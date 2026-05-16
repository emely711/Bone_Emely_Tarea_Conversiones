public class Main {

    public static void main(String[] args) {

        System.out.println("=== Actividad 2: Sistema de Registro de Estudiantes ===\n");

        try {
            Estudiante e1 = new Estudiante("Ana García", 20, 9.1);
            System.out.println("Registrado: " + e1);
        } catch (EdadInvalidaException e) {
            System.out.println("Error: " + e.getMessage());
            System.out.println("  Edad ingresada: " + e.getEdadIngresada());
        }

        try {
            Estudiante e2 = new Estudiante("Carlos López", 17, 8.5);
            System.out.println("Registrado: " + e2);
        } catch (EdadInvalidaException e) {
            System.out.println("Error: " + e.getMessage());
            System.out.println("  Edad ingresada: " + e.getEdadIngresada());
        }

        try {
            Estudiante e3 = new Estudiante("Pedro Ruiz", -5, 7.0);
            System.out.println("Registrado: " + e3);
        } catch (EdadInvalidaException e) {
            System.out.println("Error: " + e.getMessage());
            System.out.println("  Edad ingresada: " + e.getEdadIngresada());
        }

        System.out.println("\nPrograma finalizado.");
    }
}

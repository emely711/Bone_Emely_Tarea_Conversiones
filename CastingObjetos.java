public class CastingObjetos {
    public void demostrar() {
        System.out.println("--- PARTE D: Casting de Objetos (Animal / Perro) ---");

        Perro miPerro = new Perro("Rex", "Labrador");

        Animal miAnimal = miPerro;
        System.out.println("Upcasting (Perro -> Animal, automatico):");
        miAnimal.hacerSonido();

        System.out.println("\nDowncasting (Animal -> Perro, con instanceof):");
        if (miAnimal instanceof Perro) {
            Perro perroRecuperado = (Perro) miAnimal;
            perroRecuperado.buscarHueso();
        }

        System.out.println("\nCast invalido (Animal generico -> Perro):");
        Animal otroAnimal = new Animal("Gato");
        try {
            Perro perroFallido = (Perro) otroAnimal;
        } catch (ClassCastException e) {
            System.out.println("ClassCastException: " + e.getMessage());
        }

        System.out.println();
    }
}

public class Perro extends Animal{
    String raza;

    public Perro(String nombre, String raza) {
        super(nombre);
        this.raza = raza;
    }

    @Override
    public void hacerSonido() {
        System.out.println(nombre + " dice: Guau!");
    }

    public void buscarHueso() {
        System.out.println(nombre + " (" + raza + ") esta buscando un hueso.");
    }
}

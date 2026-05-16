public class MonedaNoSoportadaException extends Exception {

    private String moneda;

    public MonedaNoSoportadaException(String moneda) {
        super("Moneda no soportada: " + moneda + ". Use: USD, EUR, GBP, JPY o MXN.");
        this.moneda = moneda;
    }

    public String getMoneda() {
        return moneda;
    }
}
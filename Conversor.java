public class Conversor {
    public double tasaRespectoDolar(String moneda) throws MonedaNoSoportadaException {
        switch (moneda.toUpperCase()) {
            case "USD":
                return 1.0;
            case "EUR":
                return 0.92;
            case "GBP":
                return 0.79;
            case "JPY":
                return 149.50;
            case "MXN":
                return 17.15;
            default:
                throw new MonedaNoSoportadaException(moneda);
        }
    }

    public double convertir(String origen, String destino, double cantidad)
            throws MonedaNoSoportadaException {
        double enDolares = cantidad / tasaRespectoDolar(origen);
        double resultado = enDolares * tasaRespectoDolar(destino);
        return resultado;
    }
}
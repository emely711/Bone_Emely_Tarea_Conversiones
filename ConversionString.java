public class ConversionString {

    public void demostrar() {
        System.out.println("--- PARTE C: Conversion con Strings ---");

        String strEntero  = "2024";
        String strDecimal = "98.6";
        String strBool    = "false";

        int     entero   = Integer.parseInt(strEntero);
        double  decimal  = Double.parseDouble(strDecimal);
        boolean booleano = Boolean.parseBoolean(strBool);

        System.out.println("String \"" + strEntero  + "\" -> int     : " + entero);
        System.out.println("String \"" + strDecimal + "\" -> double  : " + decimal);
        System.out.println("String \"" + strBool    + "\" -> boolean : " + booleano);

        String s1 = String.valueOf(entero);
        String s2 = Integer.toString(entero);
        String s3 = "" + entero;

        System.out.println("\nint " + entero + " -> String:");
        System.out.println("  Metodo 1 (String.valueOf)   : " + s1);
        System.out.println("  Metodo 2 (Integer.toString) : " + s2);
        System.out.println("  Metodo 3 (concatenacion)    : " + s3);

        try {
            int invalido = Integer.parseInt("abc");
        } catch (NumberFormatException e) {
            System.out.println("\nError controlado: \"abc\" no es un numero valido.");
            System.out.println("  Detalle: " + e.getMessage());
        }

        System.out.println();
    }
}
public class ConversionExplicita {

    public void demostrar() {
        System.out.println("--- PARTE B: Conversión Explícita (Narrowing / Casting) ---");

        double original = 45.89;
        System.out.println("Valor original (double): " + original);

        float comoFloat = (float) original;
        System.out.println("  -> float  : " + comoFloat);

        int comoInt = (int) original;
        System.out.println("  -> int    : " + comoInt);

        short comoShort = (short) original;
        System.out.println("  -> short  : " + comoShort);

        byte comoByte = (byte) original;
        System.out.println("  -> byte   : " + comoByte);

        long grande   = 9_876_543_210L;
        int  overflow = (int) grande;
        System.out.println("\nOverflow: long " + grande + " -> int: " + overflow);

        System.out.println();
    }
}
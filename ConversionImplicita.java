public class ConversionImplicita {

    public void demostrar() {
        System.out.println("--- PARTE A: Conversión Implícita (Widening) ---");

        byte   valorByte   = 42;
        short  valorShort  = valorByte;
        int    valorInt    = valorShort;
        long   valorLong   = valorInt;
        float  valorFloat  = valorLong;
        double valorDouble = valorFloat;

        System.out.println("byte   = " + valorByte);
        System.out.println("short  = " + valorShort);
        System.out.println("int    = " + valorInt);
        System.out.println("long   = " + valorLong);
        System.out.println("float  = " + valorFloat);
        System.out.println("double = " + valorDouble);

        int    a = 100;
        double b = a + 3.14;
        System.out.println("100 (int) + 3.14 (double) = " + b + "  <- int promovido a double");

        System.out.println();
    }
}
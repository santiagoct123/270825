public class Archivo {
    public static void main(String[] args) {
        if (args.length >= 2) {
            int a = Integer.parseInt(args[0]);
            int b = Integer.parseInt(args[1]);
            System.out.println("Suma: " + sumar(a, b));
        } else {
            System.out.println("Por favor ingresa dos números");
        }
    }

    public static int sumar(int a, int b) {
        return a + b;
    }
}
public class Ejercicio1_3 {
    public static void main(String[] args) {
        String input = "xyz";
        try {
            int numero = Integer.parseInt(input);
            int resultado = 100 / numero;
            System.out.println("Resultado: " + resultado);
        } catch (NumberFormatException | ArithmeticException e) {
            System.out.println("Error de cálculo o conversión");
        }
    }
}
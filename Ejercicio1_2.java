public class Ejercicio1_2 {
    public static void dividir() {
        try {
            int resultado = 10 / 0;
            System.out.println("Resultado: " + resultado);
        } catch (ArithmeticException e) {
            System.out.println("Error de división por cero: " + e.getMessage());
        } finally {
            System.out.println("Limpieza final");
        }
    }

    public static void main(String[] args) {
        dividir();
    }
}
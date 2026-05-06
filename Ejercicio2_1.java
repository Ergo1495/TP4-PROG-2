public class Ejercicio2_1 {
    public static void registrarUsuario(String nombre, int edad) {
        // Validación fail-fast
        if (nombre == null || nombre.trim().isEmpty()) {
            throw new IllegalArgumentException("El nombre no puede ser nulo o estar en blanco");
        }
        if (edad < 0) {
            throw new IllegalArgumentException("La edad no puede ser negativa");
        }
        
        System.out.println("Usuario registrado: " + nombre + ", edad: " + edad);
    }

    public static void main(String[] args) {
        try {
            registrarUsuario("", -5); // Prueba con datos inválidos
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
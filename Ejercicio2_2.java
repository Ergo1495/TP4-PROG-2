public class Ejercicio2_2 {
    public static void registrarUsuario(String nombre, int edad) {
        if (nombre == null || nombre.trim().isEmpty()) {
            throw new IllegalArgumentException("El nombre no puede ser nulo o estar en blanco");
        }
        if (edad < 0) {
            throw new IllegalArgumentException("La edad no puede ser negativa.");
        }
        
        System.out.println("Usuario registrado: " + nombre + ", edad: " + edad);
    }

    public static void main(String[] args) {
        try {
            registrarUsuario("Juan", -5);
        } catch (IllegalArgumentException e) {
            System.out.println("Error específico: " + e.getMessage());
        }
    }
}
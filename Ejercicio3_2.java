// Excepción unchecked personalizada
class ProductoInvalidoException extends RuntimeException {
    public ProductoInvalidoException(String mensaje) {
        super(mensaje);
    }
}

class Producto {
    private String nombre;
    private double precio;

    public Producto(String nombre, double precio) {
        if (precio <= 0) {
            throw new ProductoInvalidoException(
                "El precio debe ser mayor a cero. Precio recibido: " + precio
            );
        }
        this.nombre = nombre;
        this.precio = precio;
    }

    @Override
    public String toString() {
        return "Producto: " + nombre + ", Precio: $" + precio;
    }
}

public class Ejercicio3_2 {
    public static void main(String[] args) {
        // NO es obligatorio usar try/catch (unchecked)
        try {
            Producto producto = new Producto("Laptop", -100.0);
            System.out.println(producto);
        } catch (ProductoInvalidoException e) {
            System.out.println("Error: " + e.getMessage());
        }
        
        // También funciona sin try/catch (demuestra que es unchecked)
        System.out.println("--- Intentando sin try/catch ---");
        // Producto p2 = new Producto("Mouse", -50.0); // Descomenta para ver el error
    }
}
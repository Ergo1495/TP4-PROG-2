import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class Ejercicio4_1 {
    public static void main(String[] args) {
        // try-with-resources: cierra automáticamente el BufferedReader
        try (BufferedReader br = new BufferedReader(new FileReader("personas.txt"))) {
            String linea;
            System.out.println("Contenido del archivo personas.txt:");
            while ((linea = br.readLine()) != null) {
                System.out.println(linea);
            }
        } catch (IOException e) {
            System.out.println("Error al leer el archivo: " + e.getMessage());
        }
        
        System.out.println("Programa terminado. El BufferedReader se cerró automáticamente.");
    }
}
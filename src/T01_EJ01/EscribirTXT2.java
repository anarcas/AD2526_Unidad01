/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package T01_EJ01;

import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardOpenOption;

/**
 *
 * @author anaranjo
 */
public class EscribirTXT2 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here

        final Path path = Paths.get("ganancias.txt");

        try {

            double cantidad = 0;
            double numero = 35d;
            // Verificamos si el archivo existe y tiene contenido
            if (Files.exists(path) && Files.size(path) > 0) {
                cantidad = Double.parseDouble(Files.readString(path));
            }

            // Si el archivo tiene contenido se suma el número a tal cantidad
            cantidad += numero;
            if (cantidad > 0) {
                System.out.println("La nueva cantidad en ganancias.txt es de: " + cantidad);
            }

            // Escribe el contenido cifrado en el archivo.
            // Si el archivo no existe, lo crea (StandardOpenOption.CREATE).
            // Si el archivo ya existe, agrega el nuevo contenido al final sin borrar lo anterior (StandardOpenOption.APPEND).
            // TRUNCATE_EXISTING = lo sobrescribe completamente
            Files.writeString(path, String.valueOf(cantidad), StandardOpenOption.CREATE, StandardOpenOption.TRUNCATE_EXISTING);

        } catch (Exception e) {
            System.err.println(e.getMessage());
        }
    }
}

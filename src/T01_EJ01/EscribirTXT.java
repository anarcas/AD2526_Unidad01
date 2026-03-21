/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package T01_EJ01;

import java.io.BufferedWriter;
import java.io.FileNotFoundException;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 *
 * @author anaranjo
 */
public class EscribirTXT {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        String archivo = "saludo.txt";
        
        // Obtenemos la fecha y hora actual
        LocalDateTime ahora = LocalDateTime.now();
        DateTimeFormatter formato = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss");
        String fechaFormateada = ahora.format(formato);
        
        String pregunta = "[" + fechaFormateada + "] - Línea 1 pregunta: Hola qué tal, cómo estás?";
        String respuesta = "[" + fechaFormateada + "] - Linea 2 responde: Hola, bien gracias!!";
        
        // new FileWriter(archivo, true) para añadir contenido a partir de la última línea

        try (BufferedWriter bw = new BufferedWriter(new FileWriter(archivo))) {
            
            // Primera línea
            bw.write(pregunta);
            // Salto de línea o salto de carro
            bw.newLine();
            // Segunda línea
            bw.write(respuesta);
            // Salto de línea o salto de carro en caso de seguir añadiendo contenido a partir de la última línea
            //bw.newLine();
            
            System.out.println("Escritura completada con éxito.");

        } catch (FileNotFoundException e1) {
            System.out.println(e1.getMessage());
        } catch (IOException e2) {
            System.out.println(e2.getMessage());
        }
    }
}

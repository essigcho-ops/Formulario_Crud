/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ec.edu.espe.trabajo.listadatos;

/**
 *
 * @author Elias
 */

import java.io.*;
import java.nio.file.*;
import org.bson.Document;
import java.util.List;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;

public class ManejoArchivos {
    private static final String CARPETA_DATOS = "datos_exportados";
    private static final Gson gson = new GsonBuilder().setPrettyPrinting().create();
    
    // Crear carpeta si no existe
    static {
        try {
            Files.createDirectories(Paths.get(CARPETA_DATOS));
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
    
    // Guardar persona en TXT
    public static void guardarEnTXT(Persona persona) {
        try {
            String nombreArchivo = CARPETA_DATOS + "/persona_" + persona.getCedula() + ".txt";
            
            try (BufferedWriter writer = new BufferedWriter(new FileWriter(nombreArchivo))) {
                writer.write("=== DATOS DE LA PERSONA ===\n");
                writer.write("Cédula: " + persona.getCedula() + "\n");
                writer.write("Nombre: " + persona.getNombre() + "\n");
                writer.write("Apellido: " + persona.getApellido() + "\n");
                writer.write("Edad: " + persona.getEdad() + "\n");
                writer.write("Fecha de registro: " + java.time.LocalDateTime.now() + "\n");
                writer.write("===========================\n");
            }
            
            System.out.println("Archivo TXT guardado: " + nombreArchivo);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
    
    // Guardar persona en JSON
    public static void guardarEnJSON(Persona persona) {
        try {
            String nombreArchivo = CARPETA_DATOS + "/persona_" + persona.getCedula() + ".json";
            
            // Convertir persona a JSON
            String json = gson.toJson(persona);
            
            // Guardar archivo
            Files.write(Paths.get(nombreArchivo), json.getBytes());
            
            System.out.println("Archivo JSON guardado: " + nombreArchivo);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
    
    // Guardar documento de MongoDB en TXT
    public static void guardarDocumentoTXT(Document doc) {
        try {
            String cedula = doc.getString("cedula");
            String nombreArchivo = CARPETA_DATOS + "/mongo_" + cedula + ".txt";
            
            try (BufferedWriter writer = new BufferedWriter(new FileWriter(nombreArchivo))) {
                writer.write("=== DATOS DESDE MONGODB ===\n");
                writer.write("Cédula: " + doc.getString("cedula") + "\n");
                writer.write("Nombre: " + doc.getString("nombre") + "\n");
                writer.write("Apellido: " + doc.getString("apellido") + "\n");
                writer.write("Edad: " + doc.getString("edad") + "\n");
                
                // Escribir campos adicionales
                for (String key : doc.keySet()) {
                    if (!key.equals("_id") && !key.equals("cedula") && 
                        !key.equals("nombre") && !key.equals("apellido") && 
                        !key.equals("edad")) {
                        writer.write(key + ": " + doc.get(key) + "\n");
                    }
                }
                writer.write("========================\n");
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
    
    // Guardar documento de MongoDB en JSON
    public static void guardarDocumentoJSON(Document doc) {
        try {
            String cedula = doc.getString("cedula");
            String nombreArchivo = CARPETA_DATOS + "/mongo_" + cedula + ".json";
            
            String json = gson.toJson(doc);
            Files.write(Paths.get(nombreArchivo), json.getBytes());
            
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
    
    // Exportar todos los datos a un archivo TXT general
    public static void exportarTodosTXT(List<Document> documentos) {
        try {
            String nombreArchivo = CARPETA_DATOS + "/todos_los_registros.txt";
            
            try (BufferedWriter writer = new BufferedWriter(new FileWriter(nombreArchivo))) {
                writer.write("=== EXPORTACIÓN COMPLETA ===\n");
                writer.write("Fecha: " + java.time.LocalDateTime.now() + "\n");
                writer.write("Total de registros: " + documentos.size() + "\n");
                writer.write("============================\n\n");
                
                for (Document doc : documentos) {
                    writer.write("Cédula: " + doc.getString("cedula") + "\n");
                    writer.write("Nombre: " + doc.getString("nombre") + "\n");
                    writer.write("Apellido: " + doc.getString("apellido") + "\n");
                    writer.write("Edad: " + doc.getString("edad") + "\n");
                    writer.write("----------------------------\n");
                }
            }
            
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
    
    // Exportar todos los datos a JSON
    public static void exportarTodosJSON(List<Document> documentos) {
        try {
            String nombreArchivo = CARPETA_DATOS + "/todos_los_registros.json";
            String json = gson.toJson(documentos);
            Files.write(Paths.get(nombreArchivo), json.getBytes());
            
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}

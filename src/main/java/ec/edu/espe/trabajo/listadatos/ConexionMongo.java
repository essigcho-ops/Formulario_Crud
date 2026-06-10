/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ec.edu.espe.trabajo.listadatos;

/**
 *
 * @author Ordenador
 */
import com.mongodb.client.MongoClient;
import com.mongodb.client.MongoClients;
import com.mongodb.client.MongoDatabase;

public class ConexionMongo {

    private static final String URI = "mongodb://localhost:27017";

    public static MongoDatabase conectar() {

        MongoClient cliente = MongoClients.create(URI);

        MongoDatabase database = cliente.getDatabase("crud_personas");

        return database;
    }
}
package com.accenture.franchise.util;

import com.mongodb.ConnectionString;
import com.mongodb.MongoClientSettings;
import com.mongodb.MongoException;
import com.mongodb.ServerApi;
import com.mongodb.ServerApiVersion;
import com.mongodb.client.MongoClient;
import com.mongodb.client.MongoClients;
import com.mongodb.client.MongoDatabase;
import org.bson.Document;

public class MongoConnectionTest {
    
    public static void main(String[] args) {
        String dbUser = System.getenv("MONGO_USER");
        String dbPassword = System.getenv("MONGO_PASSWORD");
        
        if (dbUser == null || dbPassword == null) {
            System.err.println("Error: Las variables de entorno MONGO_USER y MONGO_PASSWORD deben estar configuradas");
            return;
        }
        
        String connectionString = String.format("mongodb+srv://%s:%s@accenturebackbd.fauvyuz.mongodb.net/?appName=AccentureBackBd", dbUser, dbPassword);
        
        ServerApi serverApi = ServerApi.builder()
                .version(ServerApiVersion.V1)
                .build();
        
        MongoClientSettings settings = MongoClientSettings.builder()
                .applyConnectionString(new ConnectionString(connectionString))
                .serverApi(serverApi)
                .build();
        
        // Create a new client and connect to the server
        try (MongoClient mongoClient = MongoClients.create(settings)) {
            try {
                // Send a ping to confirm a successful connection
                MongoDatabase database = mongoClient.getDatabase("admin");
                database.runCommand(new Document("ping", 1));
                System.out.println("Pinged your deployment. You successfully connected to MongoDB!");
            } catch (MongoException e) {
                System.err.println("MongoDB connection failed: " + e.getMessage());
                e.printStackTrace();
            }
        }
    }
}

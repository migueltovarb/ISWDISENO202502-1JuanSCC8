package com.example.vehicleapi.config;

import com.mongodb.MongoException;
import com.mongodb.client.MongoDatabase;
import org.bson.Document;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class MongoPingRunner implements CommandLineRunner {

    private static final Logger logger = LoggerFactory.getLogger(MongoPingRunner.class);

    private final com.mongodb.client.MongoClient mongoClient;

    @Autowired
    public MongoPingRunner(com.mongodb.client.MongoClient mongoClient) {
        this.mongoClient = mongoClient;
    }

    @Override
    public void run(String... args) {
        try {
            MongoDatabase database = mongoClient.getDatabase("admin");
            database.runCommand(new Document("ping", 1));
            logger.info("Ping a MongoDB exitoso: conexión establecida correctamente.");
        } catch (MongoException e) {
            logger.error("Error haciendo ping a MongoDB:", e);
            throw e;
        }
    }
}

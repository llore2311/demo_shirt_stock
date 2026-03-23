package com.example.shirt.stock.demo_shirt_stock;

import org.springframework.test.context.DynamicPropertyRegistry;
import org.springframework.test.context.DynamicPropertySource;
import org.testcontainers.containers.MongoDBContainer;
import org.testcontainers.junit.jupiter.Testcontainers;
import org.testcontainers.utility.DockerImageName;

@Testcontainers
public abstract class MongoTestcontainersSupport {
    private static final DockerImageName IMAGE = DockerImageName.parse("mongo:7.0");
    private static final MongoDBContainer MONGO = new MongoDBContainer(IMAGE);

    static {
        MONGO.start();
    }

    @DynamicPropertySource
    static void mongoProperties(DynamicPropertyRegistry registry) {
        registry.add("spring.data.mongodb.uri", () -> MONGO.getReplicaSetUrl("shirt_stock_test"));
    }
}

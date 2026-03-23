package com.example.shirt.stock.demo_shirt_stock.adapter.in.web;

import com.example.shirt.stock.demo_shirt_stock.application.port.out.ProductRepository;
import com.example.shirt.stock.demo_shirt_stock.domain.model.Product;
import com.example.shirt.stock.demo_shirt_stock.infrastructure.config.ApplicationConfig;
import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.boot.autoconfigure.EnableAutoConfiguration;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.server.LocalServerPort;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Import;
import org.springframework.context.annotation.Primary;
import org.springframework.dao.DataAccessResourceFailureException;
import org.springframework.test.context.ActiveProfiles;

import java.util.List;
import java.util.concurrent.atomic.AtomicReference;

import static org.hamcrest.Matchers.equalTo;

@SpringBootTest(
        classes = RankingEndpointFailureE2ETest.TestApplication.class,
        webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT
)
@ActiveProfiles("test")
class RankingEndpointFailureE2ETest {

    @LocalServerPort
    private int port;

    @BeforeEach
    void setUp() {
        RestAssured.port = port;
        TestProductRepository.reset();
    }

    @Test
    void returnsServiceUnavailableWhenDatabaseFails() {
        TestProductRepository.failWith(new DataAccessResourceFailureException("Mongo down"));

        String requestBody = """
                {
                  "weights": [
                    {"criterion": "sales_units", "weight": 0.7},
                    {"criterion": "stock_ratio", "weight": 0.3}
                  ]
                }
                """;

        RestAssured.given()
                .contentType(ContentType.JSON)
                .body(requestBody)
                .when()
                .post("/api/products/ranking")
                .then()
                .statusCode(503)
                .body("code", equalTo("DATABASE_UNAVAILABLE"));
    }

    @Test
    void returnsInternalErrorWhenUnexpectedFailureOccurs() {
        TestProductRepository.failWith(new IllegalStateException("Unexpected boom"));

        String requestBody = """
                {
                  "weights": [
                    {"criterion": "sales_units", "weight": 0.7},
                    {"criterion": "stock_ratio", "weight": 0.3}
                  ]
                }
                """;

        RestAssured.given()
                .contentType(ContentType.JSON)
                .body(requestBody)
                .when()
                .post("/api/products/ranking")
                .then()
                .statusCode(500)
                .body("code", equalTo("INTERNAL_ERROR"));
    }

    @Configuration
    @EnableAutoConfiguration
    @ComponentScan(basePackageClasses = {RankingController.class, RestExceptionHandler.class})
    @Import(ApplicationConfig.class)
    static class TestApplication {
        @Bean
        @Primary
        ProductRepository productRepository() {
            return new TestProductRepository();
        }
    }

    static final class TestProductRepository implements ProductRepository {
        private static final AtomicReference<RuntimeException> FAILURE = new AtomicReference<>();

        @Override
        public List<Product> findAll() {
            RuntimeException failure = FAILURE.get();
            if (failure != null) {
                throw failure;
            }
            return List.of();
        }

        static void failWith(RuntimeException exception) {
            FAILURE.set(exception);
        }

        static void reset() {
            FAILURE.set(null);
        }
    }
}

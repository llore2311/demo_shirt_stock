package com.example.shirt.stock.demo_shirt_stock.adapter.in.web;

import com.example.shirt.stock.demo_shirt_stock.MongoTestcontainersSupport;
import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.server.LocalServerPort;
import org.springframework.test.context.ActiveProfiles;

import java.math.BigDecimal;
import java.util.List;

import static io.restassured.RestAssured.given;
import static org.assertj.core.api.Assertions.assertThat;
import static org.hamcrest.Matchers.equalTo;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@ActiveProfiles("test")
class RankingEndpointE2ETest extends MongoTestcontainersSupport {

    @LocalServerPort
    private int port;

    @BeforeEach
    void setUp() {
        RestAssured.port = port;
    }

    @Test
    void ranksProductsByWeightedScore() {
        String requestBody = """
                {
                  "weights": [
                    {"criterion": "sales_units", "weight": 0.9},
                    {"criterion": "stock_ratio", "weight": 0.1}
                  ]
                }
                """;

        Response response = given()
                .contentType(ContentType.JSON)
                .body(requestBody)
                .when()
                .post("/api/products/ranking");

        response.then()
                .statusCode(200)
                .body("products.size()", equalTo(6))
                .body("products[0].id", equalTo("5"))
                .body("products[1].id", equalTo("3"))
                .body("products[2].id", equalTo("1"))
                .body("products[3].id", equalTo("2"))
                .body("products[4].id", equalTo("6"))
                .body("products[5].id", equalTo("4"));

        List<BigDecimal> scores = response.jsonPath().getList("products.totalScore", BigDecimal.class);
        for (int i = 0; i < scores.size() - 1; i++) {
            assertThat(scores.get(i)).isGreaterThanOrEqualTo(scores.get(i + 1));
        }
    }

    @Test
    void returnsValidationErrorWhenCriterionBlank() {
        String requestBody = """
                {
                  "weights": [
                    {"criterion": "", "weight": 0.7},
                    {"criterion": "stock_ratio", "weight": 0.3}
                  ]
                }
                """;

        given()
                .contentType(ContentType.JSON)
                .body(requestBody)
                .when()
                .post("/api/products/ranking")
                .then()
                .statusCode(400)
                .body("code", equalTo("VALIDATION_ERROR"));
    }

    @Test
    void returnsMissingBodyErrorWhenBodyIsMissing() {
        given()
                .contentType(ContentType.JSON)
                .when()
                .post("/api/products/ranking")
                .then()
                .statusCode(400)
                .body("code", equalTo("INVALID_REQUEST_BODY"));
    }

    @Test
    void returnsMissingCriterionWeightError() {
        String requestBody = """
                {
                  "weights": [
                    {"criterion": "sales_units", "weight": 1.0}
                  ]
                }
                """;

        given()
                .contentType(ContentType.JSON)
                .body(requestBody)
                .when()
                .post("/api/products/ranking")
                .then()
                .statusCode(400)
                .body("code", equalTo("MISSING_CRITERION_WEIGHT"));
    }

    @Test
    void returnsUnknownCriterionError() {
        String requestBody = """
                {
                  "weights": [
                    {"criterion": "sales_units", "weight": 0.7},
                    {"criterion": "stock_ratio", "weight": 0.2},
                    {"criterion": "unknown_criterion", "weight": 0.1}
                  ]
                }
                """;

        given()
                .contentType(ContentType.JSON)
                .body(requestBody)
                .when()
                .post("/api/products/ranking")
                .then()
                .statusCode(400)
                .body("code", equalTo("UNKNOWN_CRITERION"));
    }

    @Test
    void returnsDuplicateCriterionError() {
        String requestBody = """
                {
                  "weights": [
                    {"criterion": "sales_units", "weight": 0.7},
                    {"criterion": "Sales-Units", "weight": 0.3}
                  ]
                }
                """;

        given()
                .contentType(ContentType.JSON)
                .body(requestBody)
                .when()
                .post("/api/products/ranking")
                .then()
                .statusCode(400)
                .body("code", equalTo("DUPLICATE_CRITERION"));
    }
}

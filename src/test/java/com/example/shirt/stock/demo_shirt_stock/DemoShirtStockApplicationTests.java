package com.example.shirt.stock.demo_shirt_stock;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.ActiveProfiles;

@SpringBootTest
@ActiveProfiles("test")
class DemoShirtStockApplicationTests extends MongoTestcontainersSupport {

	@Test
	void contextLoads() {
	}

}


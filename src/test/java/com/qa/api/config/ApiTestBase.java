package com.qa.api.config;

import io.restassured.RestAssured;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.specification.RequestSpecification;
import org.junit.jupiter.api.BeforeAll;

public class ApiTestBase {

    protected static final String BASE_URL = System.getProperty("api.baseUrl", "https://petstore.swagger.io");
    protected static RequestSpecification requestSpec;

    @BeforeAll
    static void setUp() {
        requestSpec = new RequestSpecBuilder()
                .setBaseUri(BASE_URL)
                .addHeader("Accept", "application/json")
                .addHeader("Content-Type", "application/json")
                .build();
    }
}

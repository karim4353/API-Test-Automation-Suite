
package com.example.api;

import io.restassured.RestAssured;
import io.restassured.specification.RequestSpecification;
import org.junit.jupiter.api.BeforeAll;

public class BaseTest {
    protected static RequestSpecification spec;

    @BeforeAll
    public static void setup() {
        String base = System.getenv().getOrDefault("API_BASE", "https://api.example.com");
        RestAssured.baseURI = base;
        spec = RestAssured.given().relaxedHTTPSValidation().contentType("application/json");
        String token = System.getenv().getOrDefault("API_TOKEN", "");
        if (!token.isEmpty()) {
            spec.auth().oauth2(token);
        }
    }
}

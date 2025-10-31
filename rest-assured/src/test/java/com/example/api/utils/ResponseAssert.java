
package com.example.api.utils;

import io.restassured.response.Response;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class ResponseAssert {

    public static void assertStatusCode(Response response, int expected) {
        assertEquals(expected, response.getStatusCode(), "Unexpected status code. Body: " + response.getBody().asString());
    }
}

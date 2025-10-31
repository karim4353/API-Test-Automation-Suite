
package com.example.api.utils;

import io.restassured.response.Response;
import io.restassured.module.jsv.JsonSchemaValidator;

import java.io.InputStream;

public class JsonSchemaValidatorUtil {

    public static void validateResponseSchema(String classpathSchema, Response response) {
        InputStream schemaStream = JsonSchemaValidatorUtil.class.getResourceAsStream(classpathSchema);
        if (schemaStream == null) throw new RuntimeException("Schema not found: " + classpathSchema);
        response.then().assertThat().body(JsonSchemaValidator.matchesJsonSchema(schemaStream));
    }
}

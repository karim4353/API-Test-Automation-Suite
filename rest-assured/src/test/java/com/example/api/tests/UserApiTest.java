
package com.example.api.tests;

import com.example.api.BaseTest;
import com.example.api.utils.JsonSchemaValidatorUtil;
import com.example.api.utils.ResponseAssert;
import io.restassured.http.ContentType;
import org.junit.jupiter.api.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;

public class UserApiTest extends BaseTest {

    @Test
    public void createReadUpdateDeleteUser() {
        // Create
        String payload = "{\"name\":\"John Doe\",\"email\":\"john.%s@example.com\"}".formatted(System.currentTimeMillis());
        int id = given().spec(spec).body(payload).when().post("/users").then().statusCode(201).extract().jsonPath().getInt("id");

        // Read
        given().spec(spec).when().get("/users/" + id).then().statusCode(200).body("id", equalTo(id));

        // Update
        String update = "{\"name\":\"John Updated\"}";
        given().spec(spec).body(update).when().put("/users/" + id).then().statusCode(200).body("name", equalTo("John Updated"));

        // Contract validation
        JsonSchemaValidatorUtil.validateResponseSchema("/schemas/user-schema.json", given().spec(spec).when().get("/users/" + id));

        // Delete
        given().spec(spec).when().delete("/users/" + id).then().statusCode(204);
    }
}

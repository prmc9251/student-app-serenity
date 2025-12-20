package com.studentapp;

import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;
import net.serenitybdd.rest.SerenityRest;

import java.util.List;

import static org.junit.Assert.*;

/**
 * Created by Jay Vaghani
 */
public class ProductTest {

    @org.junit.Test
    public void getAllStudentsInfo() {
        Response response = SerenityRest.given()
                .header("Content-Type", "application/json; charset=UTF-8")
                .when()
                .get("https://automationexercise.com/api/productsList");
        response.then().log().all().statusCode(200);
        // Get the raw response body as a String
        String responseBody = response.getBody().asString();

        // Extract JSON from HTML body
        String jsonString = responseBody.substring(
                responseBody.indexOf("{"),   // Start from the first `{`
                responseBody.lastIndexOf("}") + 1 // End at the last `}`
        );

        // Parse the JSON using JsonPath
        JsonPath jsonPath = new JsonPath(jsonString);

        // Validate response code
        assertEquals(200, jsonPath.getInt("responseCode"));

        // Validate products array exists and is not empty
        List<Object> products = jsonPath.getList("products");
        assertNotNull("Products array should not be null", products);
        assertTrue("Products array should not be empty", products.size() > 0);

        // Validate each product has required fields
        for (int i = 0; i < products.size(); i++) {
            assertNotNull("Product id should not be null", jsonPath.get("products[" + i + "].id"));
            assertNotNull("Product name should not be null", jsonPath.get("products[" + i + "].name"));
            assertNotNull("Product price should not be null", jsonPath.get("products[" + i + "].price"));
            assertNotNull("Product brand should not be null", jsonPath.get("products[" + i + "].brand"));
            assertNotNull("Product category should not be null", jsonPath.get("products[" + i + "].category"));
        }
    }
}
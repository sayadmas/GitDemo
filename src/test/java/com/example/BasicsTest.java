package com.example;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import org.testng.annotations.Test;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.AfterTest;
import org.testng.Assert;
import static io.restassured.RestAssured.given;

public class BasicsTest {

    @BeforeTest
    public void setup() {
        System.out.println("=== Test Setup Started ===");
        RestAssured.baseURI = "https://rahulshettyacademy.com";
    }

    @Test(description = "Add a new place and verify status code 200")
    public void addPlace() {
        System.out.println("Running: addPlace test");

        Response response = given()
            .queryParam("key", "qaclick123")
            .header("Content-Type", "application/json")
            .body("{\n" +
                "    \"location\":{\n" +
                "        \"lat\": -42.158253,\n" +
                "        \"lng\": 42.158253\n" +
                "    },\n" +
                "    \"accuracy\": 50,\n" +
                "    \"name\": \"Subash Adhikari Practice\",\n" +
                "    \"phone_number\": \"+1 412 551 3368\",\n" +
                "    \"address\": \"327 Challen Dr.\",\n" +
                "    \"types\": [\n" +
                "        \"zoo\",\n" +
                "        \"park\",\n" +
                "        \"play ground\"\n" +
                "    ],\n" +
                "    \"website\": \"https://rahulshettyacademy.com\",\n" +
                "    \"languan\": \"Hinid\" \n" +
                "}")
            .when().post("/maps/api/place/add/json")
            .then().extract().response();

        Assert.assertEquals(response.getStatusCode(), 200, "Status code should be 200");
        System.out.println("✓ Status code verified: " + response.getStatusCode());
    }

    @AfterTest
    public void teardown() {
        System.out.println("=== Test Cleanup Completed ===");
    }
}

package com.example;
import io.restassured.RestAssured;
import io.restassured.path.json.JsonPath;

import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

import org.testng.Assert;

public class Basics {
    public static void main(String[] args) {
     //Validate iff Add Place API is working as expected
     //given - all input details
     //when - user calls Add Place API with given details
     //then - validate if Add Place API is working as expected
     
     RestAssured.baseURI = "https://rahulshettyacademy.com";
     String requestBody = "{\n" +
             "  \"location\": {\n" +
             "    \"lat\": -38.383494,\n" +
             "    \"lng\": 33.427362\n" +
             "  },\n" +
             "  \"accuracy\": 50,\n" +
             "  \"name\": \"Frontline house\",\n" +
             "  \"phone_number\": \"(+91) 983 893 3937\",\n" +
             "  \"address\": \"29, side layout, cohen 09\",\n" +
             "  \"types\": [\"shoe park\", \"shop\"],\n" +
             "  \"website\": \"http://google.com\",\n" +
             "  \"language\": \"French-IN\"\n" +
             "}";
    
    String response = given().log().all().queryParam("key", "qaclick123")
        .header("Content-Type", "application/json").body(requestBody)   
        .when().post("/maps/api/place/add/json")
        .then().assertThat().statusCode(200).body("scope", equalTo("APP"))
        .header("Server", "Apache/2.4.52 (Ubuntu)").extract().response().asString();
                        //Add Place -> Update Place with new Address-> Get Place to validate if new address is present in response

    JsonPath jPath = new JsonPath(response);
    String placeId =jPath.getString("place_id");

    System.out.println(placeId);

    String newAddress = "327 Challen Dr.";

    given().queryParam("key", "qaclick123").header("Content-Type","application/json")
    .body("{\n" + //
                "    \"place_id\": \""+placeId+"\",\n" + //
                "    \"address\": \""+ newAddress +"\",\n" + //
                "    \"key\": \"qaclick123\"\n" + //
                "}")
    .when().put("maps/api/place/update/json")
    .then().assertThat().statusCode(200).body("msg", equalTo("Address successfully updated"));

    String getRespose = given().queryParam("key", "qaclick123"). queryParam("place_id", placeId)
    .when().get("maps/api/place/get/json")
    .then().extract().body().asString();

    System.out.println(getRespose);

    JsonPath jPath2 = new JsonPath(getRespose);
    String updatedAddress = jPath2.getString("address");

    Assert.assertEquals(newAddress,updatedAddress);
    System.out.println("newAddres = " + newAddress + " and updatedAddress = " + updatedAddress);
    
    }
}    

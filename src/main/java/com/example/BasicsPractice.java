package com.example;
import static io.restassured.RestAssured.given;

import io.restassured.RestAssured;
import io.restassured.path.json.JsonPath;

public class BasicsPractice {
    public static void main(String[] args) {
        
        RestAssured.baseURI = "https://rahulshettyacademy.com";
        String reqBody = "{\n" +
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
        
        String response = given().body(reqBody).queryParam("key", "qaclick123")
        .header("Content-Type","application/json")
        .when().post("/maps/api/place/add/json")
        .then().assertThat().header("Server", "Apache/2.4.52 (Ubuntu)").extract().response().asString();
        
        System.out.println(response);
        JsonPath jp = new JsonPath(response);
        String placeID = jp.getString("place_id"); //stored placeID 

        System.out.println(placeID);

        

    

}
}

package com.example;

import org.testng.Assert;
import org.testng.annotations.Test;

import io.restassured.path.json.JsonPath;

public class ComplexJsonPractise {
    @Test
    public void complexJsonTest(){
        JsonPath js = new JsonPath(Reusable.address());
        int count = js.getInt("courses.size()");
        int purchaseAmount = js.getInt("dashboard.purchaseAmount");
        System.out.println(count);
        int totalAmount = 0;
        for (int i = 0; i < count; i ++)
            {
            int price = js.getInt("courses["+i+"].price");
            int copies = js.getInt("courses["+i+"].copies");
               totalAmount += copies * price;
            }
            Assert.assertEquals(purchaseAmount, totalAmount);            
            
            System.out.println("the total amount is equal to " + totalAmount);


    }
}

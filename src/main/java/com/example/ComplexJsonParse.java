package com.example;

import org.testng.Assert;

import io.restassured.path.json.JsonPath;

public class ComplexJsonParse {
/*1. Print No of courses returned by API
2.Print Purchase Amount
3. Print Title of the first course
4. Print All course titles and their respective Prices
5. Print no of copies sold by RPA Course
6. Verify if Sum of all Course prices matches with Purchase Amount */

    public static void main(String[] args) {

        JsonPath js = new JsonPath(Reusable.address());
        int courseCount = js.getInt("courses.size()");
        System.out.println(courseCount);

        int purchaseAmount = js.getInt("dashboard.purchaseAmount");
        System.out.println(purchaseAmount);

        String firstCourseTitle = js.getString("courses[0].title");
        System.out.println(firstCourseTitle);

        for(int i = 0; i < courseCount; i++) {
            String courseTitle = js.getString("courses[" + i + "].title");
            int coursePrice =  js.getInt("courses["+i+"].price");
            System.out.println(courseTitle);
            System.out.println(coursePrice);
        }
//5. Print no of copies sold by RPA Course
System.out.println("Number of copies of RPA titles course:");
        for (int i = 0; i < courseCount; i ++){
            String courseTitle = js.getString("courses[" + i + "].title");
            if(courseTitle.equalsIgnoreCase("RPA")){
                int copies = js.getInt("courses["+i+"].copies");
                System.out.println(copies);
                break;
            }
        }
    System.out.println("6. Verify if Sum of all Course prices matches with Purchase Amount");
    int totalAmount = 0;
    for (int i = 0; i< courseCount; i++) {
        int price = js.getInt("courses["+i+"].price");
        int copies = js.getInt("courses["+i+"].copies");
        totalAmount += price * copies;
    }
    System.out.println("Calculated total amount: " + totalAmount);
    Assert.assertEquals(purchaseAmount,totalAmount);
    // if (totalAmount == purchaseAmount) {
    //     System.out.println("Verified: total amount matches purchase amount");
    // } else {
    //     System.out.println("Mismatch: total amount does not match purchase amount");
    // }
    }

}

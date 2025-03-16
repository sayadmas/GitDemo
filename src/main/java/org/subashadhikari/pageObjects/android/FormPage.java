package org.subashadhikari.pageObjects.android;

import com.google.common.collect.ImmutableMap;
import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.Activity;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.subashadhikari.utils.AndroidActionLists;

public class FormPage extends AndroidActionLists {
    AndroidDriver driver;

    public FormPage(AndroidDriver driver){
        super(driver);
        this.driver=driver;
        PageFactory.initElements(new AppiumFieldDecorator(driver),this);
    }


    //driver.findElement(By.id("com.androidsample.generalstore:id/nameField")).sendKeys("Subash");
    @AndroidFindBy(id = "com.androidsample.generalstore:id/nameField")
    private WebElement nameField;

    ////android.widget.RadioButton[@resource-id="com.androidsample.generalstore:id/radioMale"]
    @AndroidFindBy(xpath = "//android.widget.RadioButton[@resource-id='com.androidsample.generalstore:id/radioMale']")
    private WebElement radioMale;
    @AndroidFindBy(xpath = "//android.widget.RadioButton[@resource-id='com.androidsample.generalstore:id/radioFemale']")
    private WebElement radioFemale;

//    driver.findElement(By.id("com.androidsample.generalstore:id/spinnerCountry")).click();
//    driver.findElement(AppiumBy.androidUIAutomator(
//    "new UiScrollable(new UiSelector()).scrollIntoView(text(\"Argentina\"));"));
//    driver.findElement(AppiumBy.androidUIAutomator("new UiSelector().text(\"Argentina\")")).click();
    @AndroidFindBy(id = "com.androidsample.generalstore:id/spinnerCountry")
    private WebElement country;

    //driver.findElement(By.id("com.androidsample.generalstore:id/btnLetsShop")).click();
    @AndroidFindBy(id = "com.androidsample.generalstore:id/btnLetsShop")
    private WebElement buttonClick;


    public void setCountry(String countryName){
        country.click();
        ScrollToText(countryName);
        driver.findElement(AppiumBy.androidUIAutomator(String.format("new UiSelector().text(\""+countryName+ "\");"))).click();
    }
    public void setNameField(String name){
        nameField.sendKeys(name);
        driver.hideKeyboard();
    }

    public void setGender (String gender){
        if(gender.equalsIgnoreCase("male")){
            radioMale.click();
        }else{
            radioFemale.click();
        }
    }

    public ProductCatalogue submitForm(){
        buttonClick.click();
        return new ProductCatalogue(driver);
    }
    public void setActivity(){

        ((JavascriptExecutor)driver).executeScript("mobile:startActivity", ImmutableMap.of( "intent",
                "com.androidsample.generalstore/com.androidsample.generalstore.SplashActivity"));
        System.out.println("Switched Back To Main Activity Screen");
    }

}

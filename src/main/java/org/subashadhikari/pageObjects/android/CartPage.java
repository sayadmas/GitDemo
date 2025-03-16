package org.subashadhikari.pageObjects.android;

import com.google.common.collect.ImmutableMap;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.remote.RemoteWebElement;
import org.openqa.selenium.support.PageFactory;
import org.subashadhikari.utils.AndroidActionLists;
import org.testng.Assert;

import java.util.List;

public class CartPage extends AndroidActionLists {
    AndroidDriver driver;

    public CartPage(AndroidDriver driver){
        super(driver);
        this.driver=driver;
        PageFactory.initElements(new AppiumFieldDecorator(driver),this);
    }

    @AndroidFindBy(id = "com.androidsample.generalstore:id/productPrice")
    private List<WebElement> prductList;

    @AndroidFindBy (id = "com.androidsample.generalstore:id/totalAmountLbl")
    private WebElement totalAmount;

    @AndroidFindBy (className = "android.widget.CheckBox")
    private WebElement checkBox;

    @AndroidFindBy(id = "com.androidsample.generalstore:id/termsButton")
    private WebElement termsButton;

    @AndroidFindBy(id ="android:id/button1" )
    private WebElement button;

    @AndroidFindBy(id= "com.androidsample.generalstore:id/btnProceed")
    private WebElement proceedButton;

    public void clickProceedButton(){
        proceedButton.click();
    }

    public void clickButton(){
        button.click();
    }

    public void longClickTermsButton(){
    ((JavascriptExecutor)driver).executeScript(
    "mobile:longClickGesture",ImmutableMap.of("elementId",((RemoteWebElement)termsButton).getId()));
    }

    public void clickCheckBox(){
        checkBox.click();
    }

    public List<WebElement> getPrductList(){
        return  prductList;
    }

    public double getTotalAmount() {
        // Storing a list of webElements for the FOR loop
        double totalsum = 0;
        for (WebElement element : prductList) {
            String amountString = element.getText();
            double price = Double.parseDouble(amountString.substring(1));
            totalsum += price;
        }
        Assert.assertEquals(Double.parseDouble(totalAmount.getText().substring(1)), totalsum);
        return totalsum;
    }



}

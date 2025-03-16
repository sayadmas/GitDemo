package org.subashadhikari.pageObjects.android;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.subashadhikari.utils.AndroidActionLists;

public class ProductCatalogue extends AndroidActionLists {
    AndroidDriver driver;

    public ProductCatalogue(AndroidDriver driver){
        super(driver);
        this.driver=driver;
        PageFactory.initElements(new AppiumFieldDecorator(driver),this);
    }

    @AndroidFindBy(xpath = "//android.widget.TextView[@text='ADD TO CART']")
    private WebElement addToCart;

    public void addToCartByIndex (int index){
        addToCart.click();
    }

    @AndroidFindBy (id = "com.androidsample.generalstore:id/appbar_btn_cart")
    private WebElement CartPage;


    public CartPage goToCartPage(){
        CartPage.click();
        return new CartPage(driver);
    }
}

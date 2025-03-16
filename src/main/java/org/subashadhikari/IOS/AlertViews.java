package org.subashadhikari.IOS;

import io.appium.java_client.ios.IOSDriver;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;
import io.appium.java_client.pagefactory.iOSXCUITFindBy;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.subashadhikari.utils.IOSActionLists;

public class AlertViews extends IOSActionLists {
    IOSDriver driver;

    public AlertViews(IOSDriver driver){
        super(driver);
        this.driver=driver;
        PageFactory.initElements(new AppiumFieldDecorator(driver),this);
    }

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeStaticText[@name=\"Text Entry\"]")
    private WebElement textEntry;

    @iOSXCUITFindBy(iOSNsPredicate = "type == \"XCUIElementTypeTextField\"")
    private WebElement typeTextField;

    @iOSXCUITFindBy(iOSClassChain = "**/XCUIElementTypeButton[`name == \"OK\"`]")
    private WebElement typeButton;

    @iOSXCUITFindBy(iOSNsPredicate = "name == \"Secure Text Entry\"")
    private WebElement secureTextEntry;

    @iOSXCUITFindBy(iOSClassChain = "**/XCUIElementTypeCell")
    private WebElement typeCell;

    @iOSXCUITFindBy(xpath = "//XCUIElementTypeButton[@name='OK']")
    private WebElement okButton;

    @iOSXCUITFindBy(iOSNsPredicate =  "name BEGINSWITH[c] 'Confirm' AND value ENDSWITH 'Cancel'")
    private WebElement confirmPopup;

    @iOSXCUITFindBy(iOSNsPredicate = "name == 'Confirm'")
    private WebElement confirmButton;

    public void clickConfirmButton(){
        confirmButton.click();
    }

    public void clickConfirmPopup(){
        confirmPopup.click();
    }

    public void getOkButton(){
        okButton.click();
    }

    public void setTypeCell(String text){
        typeCell.sendKeys(text);
    }

    public void getSecureTextEntry(){
        secureTextEntry.click();
    }

    public void getButton(){
        typeButton.click();
    }

    public void setTypeTextField(String text){
        typeTextField.sendKeys(text);
    }

    public void selectTextEntry(){
        textEntry.click();
    }



}

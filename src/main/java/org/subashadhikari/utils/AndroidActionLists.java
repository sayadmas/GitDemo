package org.subashadhikari.utils;

import com.google.common.collect.ImmutableMap;
import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.remote.RemoteWebElement;

public class AndroidActionLists extends AppiumUtils{
    AndroidDriver driver;
    public AndroidActionLists (AndroidDriver driver){
        this.driver = driver;
    }

    public void longPressAction(WebElement element){
        ((JavascriptExecutor) driver).executeScript("mobile: longClickGesture", ImmutableMap.of(
                "elementId", ((RemoteWebElement) element).getId(), "duration", 2000));

    }
    public void ScrollToEndAction(){
        boolean canScrollMore;
        do {
            canScrollMore = (Boolean) ((JavascriptExecutor) driver).executeScript(
                    "mobile: scrollGesture", ImmutableMap.of(
                            "left", 100, "top", 100, "width", 200, "height", 200,
                            "direction", "down", "percent", 1.0));
        }while(canScrollMore);
    }
    public void SwipeAction(WebElement element, String direction){
        ((JavascriptExecutor) driver).executeScript("mobile: swipeGesture", ImmutableMap.of(
                "elementId", ((RemoteWebElement)element).getId(),
                "direction", direction.toLowerCase(),
                "percent", 0.75
        ));
    }

    public void DragDropAction(WebElement element, int x, int y) {
        ((JavascriptExecutor) driver).executeScript("mobile: dragGesture", ImmutableMap.of(
                "elementId", ((RemoteWebElement) element).getId(),
                "endX", x,
                "endY", y
        ));

    }
    public void ScrollToText(String text)   {
        driver.findElement(AppiumBy.androidUIAutomator(
                String.format("new UiScrollable(new UiSelector()).scrollIntoView(text(\"" + text + "\"));")));
    }
}

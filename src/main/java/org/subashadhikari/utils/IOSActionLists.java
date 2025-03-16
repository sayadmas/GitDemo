package org.subashadhikari.utils;

import com.google.common.collect.ImmutableMap;

import io.appium.java_client.AppiumDriver;
import io.appium.java_client.ios.IOSDriver;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.remote.RemoteWebElement;

import java.util.HashMap;
import java.util.Map;

public class IOSActionLists extends AppiumUtils {
    IOSDriver driver;

    public IOSActionLists(IOSDriver driver){
        this.driver = driver;
    }

    public void longPressAction(WebElement element, int durationInSeconds){
//        ((JavascriptExecutor)driver).executeScript(
//                "mobile:touchAndHold", ImmutableMap.of(
//                        "elementId", ((RemoteWebElement)element).getId(), "duration", durationInSeconds));
        Map<String, Object> parameter = new HashMap<>();
        parameter.put("element", ((RemoteWebElement)element).getId());
        parameter.put("duration", durationInSeconds);
        driver.executeScript("mobile:touchAndHold", parameter);
    }
    public void ScrollToEndAction(){
        boolean canScrollMore;
        do {
            canScrollMore = (Boolean) ((JavascriptExecutor) driver).executeScript(
                    "mobile: scroll", ImmutableMap.of(
                            "left", 100, "top", 100, "width", 200, "height", 200,
                            "direction", "down", "percent", 1.0));
        }while(canScrollMore);
    }
    public void SwipeAction(WebElement element, String direction){
        for(int i = 0; i < 6; i++) {
            Map<String, Object> parameter1 = new HashMap<>();
            parameter1.put("direction", "left");
            driver.executeScript("mobile:swipe", parameter1);
        }
    }

    public void DragAndDropAction(WebElement element, int x, int y) {
        ((JavascriptExecutor) driver).executeScript("mobile: dragGesture", ImmutableMap.of(
                "elementId", ((RemoteWebElement) element).getId(),
                "endX", x,
                "endY", y
        ));
    }
    public void ScrollToWebElement(WebElement element)   {
        Map<String, Object> scrollObject = new HashMap<>();
        scrollObject.put("direction", "down");
        scrollObject.put("element", ((RemoteWebElement)element).getId());
        ((JavascriptExecutor)driver).executeScript("mobile: scroll", scrollObject);
    }
    public void IOSSliderTest(WebElement slider, String percentage) throws InterruptedException {
        slider.sendKeys(percentage);
    }
}

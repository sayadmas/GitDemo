package org.subashadhikari.utils;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;
import io.appium.java_client.AppiumDriver;
import io.appium.java_client.service.local.AppiumDriverLocalService;
import io.appium.java_client.service.local.AppiumServiceBuilder;
import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.io.File;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.time.Duration;
import java.util.HashMap;
import java.util.List;

public class AppiumUtils {
    public AppiumDriverLocalService service;

    public void startService(String ipAddress, int port){
        service = new AppiumServiceBuilder().
                withAppiumJS(new File("//usr//local//lib//node_modules//appium/build//lib//main.js"))
                .withIPAddress(ipAddress).usingPort(port).build();
        service.start();
    }


    public Double getFormattedAmount(String amount) {
        return Double.parseDouble(amount.substring(1));
    }

    public void waitForElementToAppear(WebElement element, String attribute, String value, AppiumDriver driver) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        wait.until(ExpectedConditions.attributeContains((element), attribute, value));
    }

    public List<HashMap<String, String>> getJsonData(String jsonFilePath) throws IOException {
        String jsonData = FileUtils.readFileToString(new File(jsonFilePath), StandardCharsets.UTF_8);

        ObjectMapper mapper = new ObjectMapper();
        List<HashMap<String, String>> data = mapper.readValue(
                jsonData, new TypeReference<List<HashMap<String, String>>>() {});
        return data;
    }

    public String getScreenshotPath(String testCaseName, AppiumDriver driver) throws IOException {
        File source = driver.getScreenshotAs(OutputType.FILE);
        String destinationFileName =System.getProperty("user.dir") +"//reports//" + testCaseName+".png";
        FileUtils.copyFile(source, new File(destinationFileName));
        return destinationFileName;
    }

}

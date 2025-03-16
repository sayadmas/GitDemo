package Utils;


import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;

import org.subashadhikari.pageObjects.android.FormPage;
import org.subashadhikari.utils.AppiumUtils;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;

import java.io.FileInputStream;

import java.io.IOException;
import java.net.URI;
import java.net.URISyntaxException;
import java.time.Duration;
import java.util.Properties;

public class AndroidBaseTest extends AppiumUtils {
    public AndroidDriver driver;
//    public AppiumDriverLocalService service;
    public FormPage formPage;

    //This class must run before any class is run so @BeforeClass
    @BeforeClass (alwaysRun = true)
    public void ConfigureAppium() throws URISyntaxException, IOException {
        //service has been instantiated just above this Method.
        Properties globalProperties = new Properties();
        FileInputStream fis = new FileInputStream(System.getProperty("user.dir") +
                "//src//main//java//org//subashadhikari//globalResources//globalData.properties");
        globalProperties.load(fis);
        String ipAddress = globalProperties.getProperty("ipAddress");
        String port = globalProperties.getProperty("port");

        startService(ipAddress, Integer.parseInt(port));


        UiAutomator2Options options = new UiAutomator2Options();
        //for real android device testing you should just change the following code to
        //options.setDeviceName("Android Device");
        options.setDeviceName("Subash Emulator");
        options.setApp("//Users//subashadhikari//Documents//Appium//src//test//resources//General-Store.apk");

        //driver has been instantiated just above this Method.
        driver = new AndroidDriver(new URI("http://127.0.0.1:4723").toURL(), options);
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        formPage = new FormPage(driver);

    }
    //This class must run after all the classes is run so @AfterClass
    @AfterClass (alwaysRun = true)
    public void closeAll(){
        driver.quit();
        service.stop();
    }

}

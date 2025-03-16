package Utils;

import io.appium.java_client.ios.IOSDriver;
import io.appium.java_client.ios.options.XCUITestOptions;
import io.appium.java_client.service.local.AppiumDriverLocalService;
import io.appium.java_client.service.local.AppiumServiceBuilder;

import org.subashadhikari.IOS.HomePage;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;

import java.io.File;
import java.net.MalformedURLException;
import java.net.URI;
import java.net.URISyntaxException;
import java.time.Duration;

public class IOSBaseTest {
        public IOSDriver driver;
        public AppiumDriverLocalService service;
        public HomePage homePage;

        @BeforeClass(alwaysRun = true)//This class must run before any class is run so @BeforeClass
        public void ConfigureAppium() throws URISyntaxException, MalformedURLException {
            //service has been instantiated just above this Method.
            service = new AppiumServiceBuilder().
                    withAppiumJS(new File("//usr//local//lib//node_modules//appium/build//lib//main.js"))
                    .withIPAddress("127.0.0.1").usingPort(4723).build();
            service.start();

            XCUITestOptions options = new XCUITestOptions();
            options.setDeviceName("iPhone SE (3rd generation)");
            options.setApp(
                    "//Users//subashadhikari//Library//Developer//Xcode//DerivedData//UIKitCatalog-guomghicyrnfvlbmdciqdkhxaqlo//Build//Products//Debug-iphonesimulator//UIKitCatalog.app");
            options.setPlatformVersion("18.2");
            //Server installs Appium-WebDriver agent device, so it takes time so waiting time is given
            options.setWdaLaunchTimeout(Duration.ofSeconds(20));

            //driver has been instantiated just above this Method.
            driver = new IOSDriver(new URI("http://127.0.0.1:4723").toURL(), options);
            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
            homePage = new HomePage(driver);
        }
        //This class must run after all the classes is run so @AfterClass
        @AfterClass(alwaysRun = true)
        public void closeAll() {
            driver.quit();
            service.stop();
        }
    }


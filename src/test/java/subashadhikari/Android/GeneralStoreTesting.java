package subashadhikari.Android;

import Utils.AndroidBaseTest;
import org.subashadhikari.pageObjects.android.CartPage;
import org.subashadhikari.pageObjects.android.ProductCatalogue;

import org.testng.annotations.BeforeMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import java.io.IOException;
import java.util.HashMap;
import java.util.List;

public class GeneralStoreTesting extends AndroidBaseTest {

    @Test (dataProvider = "getData", groups = "smoke" )
    public void GeneralStoreTest(HashMap<String , String> input) {

        formPage.setNameField(input.get("name"));
        formPage.setGender(input.get("gender"));
        formPage.setCountry(input.get("country"));
        ProductCatalogue productCatalogue = formPage.submitForm();
        productCatalogue.addToCartByIndex(0);
        productCatalogue.addToCartByIndex(0);
        CartPage cartPage = productCatalogue.goToCartPage();
        cartPage.getTotalAmount();
        cartPage.clickCheckBox();
        cartPage.longClickTermsButton();
        cartPage.clickButton();
        cartPage.clickProceedButton();
    }
    @DataProvider
    public Object[] [] getData() throws IOException {
        List<HashMap<String,String>> data = getJsonData(System.getProperty("user.dir") +
                "//src//test//java//Utils//inputData.json");
        return new Object[][]{{data.get(0)}};
    }
    @BeforeMethod(alwaysRun = true)
    public void preSetup() {

        formPage.setActivity();
//        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
//        wait.until(ExpectedConditions.attributeContains(driver.findElement(By.id(
//                "com.androidsample.generalstore:id/toolbar_title")),"text", "General Store"));
    }
}



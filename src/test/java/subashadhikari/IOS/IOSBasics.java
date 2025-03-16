package subashadhikari.IOS;

import Utils.IOSBaseTest;
import org.subashadhikari.IOS.AlertViews;
import org.testng.annotations.Test;

public class IOSBasics extends IOSBaseTest {
    @Test(groups = "Regressions")
    public void IOSBasicTest() throws InterruptedException {
        homePage.selectAlertViews();
        AlertViews alertViews = homePage.selectAlertViews();
        alertViews.selectTextEntry();
        alertViews.setTypeTextField("Subash");
        alertViews.getButton();
        alertViews.getSecureTextEntry();
        alertViews.setTypeCell("Subash");
        alertViews.getOkButton();
        alertViews.clickConfirmPopup();
        alertViews.clickConfirmButton();
    }
}

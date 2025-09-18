package scripts.novartisManagement;

import com.aventstack.extentreports.ExtentTest;
import framework.features.loginManagement.Login;
import framework.features.navApp.TopMenuClassic;
import framework.utility.common.AssertionParallel;
import framework.utility.common.DriverFactory;
import framework.utility.common.Utils;
import framework.utility.globalConst.ConfigInput;
import framework.utility.globalConst.Constants;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;
import scripts.TestInit;

import java.util.concurrent.TimeUnit;

public class NovartisTests extends TestInit {

    @Parameters({"page"})
    @Test
    public void performanceExportReport(String page) {

        // get the page url
        String url = null;
        switch(page){
            case "performance":
                url = ConfigInput.performanceURL;
                break;
            case "geo":
                url = ConfigInput.geoURL;
                break;
        }

        ExtentTest t1 = pNode.createNode("performanceExportReport", "performanceExportReport");
        AssertionParallel assertion = null;
        WebDriver driver = null;
        Login login = null;
        String wHandle = null;
        try {
            driver = DriverFactory.createDriver();
            driver.manage().timeouts().implicitlyWait(12, TimeUnit.SECONDS);
            driver.manage().window().maximize();
            WebDriverWait wait = new WebDriverWait(driver, 12);
            assertion = new AssertionParallel(driver, t1);
            TopMenuClassic topMenu = new TopMenuClassic(driver, t1);
            login = new Login(driver, t1);

            wHandle = driver.getWindowHandle();

            // Login to IC
            login.login(url);
            Utils.captureScreen(driver, t1);
            topMenu.clickOnMoreOptions();
            topMenu.clickOnExport();
            topMenu.clickOnExportAsExcel();
            t1.pass("Successfully Downloaded the reports!");
            Thread.sleep(Constants.MAX_LONG_WAIT_TIME);
            Utils.switchToMainWindow(driver, wHandle);
            Utils.captureScreen(driver, t1);
            topMenu.clickOnLogout();

            if(topMenu.getLogOutMessage().contains("You have logged out")){
                t1.pass("Successfully logged out");
            }else{
                t1.fail("failed to Logout");
            }
            Utils.captureScreen(driver, t1);
        } catch (Exception e) {
            markTestAsFailure(e, t1);
        } finally {
            driver.quit();
        }
        assertion.finalizeSoftAsserts();
    }

}

package framework.utility.common;

import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.MediaEntityBuilder;
import framework.utility.globalConst.Constants;
import framework.utility.reportManager.ScreenShot;
import org.openqa.selenium.*;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.Set;

public class Utils {

    private static final Logger logger = LoggerFactory.getLogger(ExcelUtils.class);
    private static WebDriver driver;

    public static void restoreWindowSize(WebDriver driver) {
        driver.manage().window().setSize(new Dimension(768, 768));
    }

    public static void switchToMainWindow(WebDriver driver, String mainHandle) {
        Set<String> listHandles = driver.getWindowHandles();

        for (String handle : listHandles) {
            if (!handle.equalsIgnoreCase(mainHandle)) {
                driver.switchTo().window(handle);
                driver.close();
            }
        }
        driver.switchTo().window(mainHandle);
        System.out.println("Switch to Main Window.");
    }
    public static void maximizeWindowsSize(WebDriver driver) {
        driver.manage().window().maximize();
    }

    public static void setValueUsingJs(WebElement elem, String value) {
        driver = DriverFactory.getDriver();
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].value='" + value + "';", elem);
    }

    public static void setCssUsingJs(String attribute, String value, WebElement elem) {
        String val = attribute + ":" + value;
        driver = DriverFactory.getDriver();
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].setAttribute('style', '" + val + "')", elem);
    }

    public static void highLightElement(WebElement webElement) {
        JavascriptExecutor js = (JavascriptExecutor) DriverFactory.getDriver();
        js.executeScript("arguments[0].setAttribute('style','background-color:yellow; border: 2px solid red;');", webElement);
    }

    /**
     * Switch to Frame
     *
     * @param frame
     */
    public static void switchToFrame(int frame) {
        DriverFactory.getDriver().switchTo().defaultContent();
        DriverFactory.getDriver().switchTo().frame(frame);
        System.out.println("Switching to frame with id " + frame);
    }

    public static void switchToContentFrame() throws Exception {
        WebDriver driver = DriverFactory.getDriver();
        WebDriverWait wait = new WebDriverWait(driver, Constants.EXPLICIT_WAIT_TIME);
        driver.switchTo().defaultContent();
        wait.until(ExpectedConditions.frameToBeAvailableAndSwitchToIt(0));
        Thread.sleep(Constants.MAX_WAIT_TIME);
        System.out.println("Switch to Content Frame");
    }

    public static void switchToDefaultContent() {
        DriverFactory.getDriver().switchTo().defaultContent();
        logger.info("Switch To Default Content");
        try {
            Thread.sleep(Constants.MAX_WAIT_TIME);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }

    /**
     * scroll To Bottom Of Page
     */
    public static void scrollToBottomOfPage() {
        driver = DriverFactory.getDriver();
        ((JavascriptExecutor) driver).executeScript("window.scrollTo(0, document.body.scrollHeight)");
        try {
            Thread.sleep(1200);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }

    public static void scrollToBottomOfPage(WebDriver driver) {
        ((JavascriptExecutor) driver).executeScript("window.scrollTo(0, document.body.scrollHeight)");
        try {
            Thread.sleep(1200);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }

    public static void scrollToMiddleOfPage() {
        driver = DriverFactory.getDriver();
        ((JavascriptExecutor) driver).executeScript("window.scrollTo(0, 500)");
    }

    public static void scrollToTopOfPage() {
        driver = DriverFactory.getDriver();
        ((JavascriptExecutor) driver).executeScript("window.scrollTo(0, 0)");
    }

    public static void scrollUntilElementIsVisible(WebElement element) {
        driver = DriverFactory.getDriver();
        try {
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView()", element);
        } catch (NoSuchElementException e) {
            e.printStackTrace();
        }
    }

    /**
     * Scroll to a particular element
     *
     * @param scrollArea
     */
    public static void scrollToAnElement(WebElement scrollArea) {
        driver = DriverFactory.getDriver();
        Actions actions = new Actions(driver);
        actions.moveToElement(scrollArea);
        actions.perform();
    }



    public static void captureScreen(WebDriver driver, ExtentTest t1) throws IOException {
        t1.info("", MediaEntityBuilder.createScreenCaptureFromPath(ScreenShot.captureScreen(driver)).build());
    }

    public static void createDirectoryIfNotPresent(String dirPath) {
        File dirToCheck = new File(dirPath);
        if (!dirToCheck.exists())
            dirToCheck.mkdir();
    }

    public static void createFileIfNotPresent(String dirPath) throws IOException {
        File file = new File(dirPath);
        if (!file.exists())
            file.createNewFile();
    }

    public static boolean checkIfContentFrameExist(ExtentTest t1) throws Exception {
        try {
            DriverFactory.getDriver().switchTo().defaultContent();
            Thread.sleep(1000);
            DriverFactory.getDriver().switchTo().frame(0);
            Thread.sleep(1000);
            t1.pass("Successfully switched to Content Frame");
            return true;
        } catch (NoSuchFrameException e) {
            return false;
        }
    }

    public static void clearCsv(String fileName) {
        try {
            FileWriter fw = null;
            fw = new FileWriter(fileName, false);
            PrintWriter pw = new PrintWriter(fw, false);
            pw.flush();
            pw.close();
            fw.close();
        } catch (IOException e) {
            // Assertion.failAndStopTest("Exception " + e);
            e.printStackTrace();
        }

    }

    public static void pageRefresh() throws Exception {
        DriverFactory.getDriver().navigate().refresh();
        Thread.sleep(8000);
    }


}

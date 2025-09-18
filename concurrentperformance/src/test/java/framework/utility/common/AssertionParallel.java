package framework.utility.common;

import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.MediaEntityBuilder;
import com.aventstack.extentreports.markuputils.Markup;
import com.aventstack.extentreports.markuputils.MarkupHelper;
import framework.utility.propertiesManager.MessageReader;
import framework.utility.reportManager.ScreenShot;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.asserts.SoftAssert;

import java.io.IOException;
import java.math.BigDecimal;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;

public class AssertionParallel {
    private WebDriverWait wait, smallWait;
    private WebDriver driver;
    private SoftAssert sAssert;
    private ExtentTest pNode;

    public AssertionParallel(WebDriver driver, ExtentTest t1) {
        this.driver = driver;
        sAssert = new SoftAssert();
        pNode = t1;
        wait = new WebDriverWait(driver, 12);
        smallWait = new WebDriverWait(driver, 6);
    }

    public void markTestAsFailure(String message, ExtentTest t1) {
        t1.fail(message);
        try {
            t1.fail("", MediaEntityBuilder.createScreenCaptureFromPath(ScreenShot.captureScreen(driver)).build());
        } catch (IOException e) {
            e.printStackTrace();
        }
        Assert.fail("Test failed stopping execution!");
    }

    public void markAsFailure(String message) {
        getSoftAssert().fail(message);
    }

    public void markAsFailure(String message, ExtentTest node) {
        node.fail(message);
        getSoftAssert().fail(message);
    }

    public SoftAssert getSoftAssert() {
       /* if (sAssert == null) {
            sAssert = new SoftAssert();
        }*/
        return sAssert;
    }

    public void finalizeSoftAsserts() {
        try {
            getSoftAssert().assertAll();
        } catch (Exception e) {
            ;
        } finally {
            resetSoftAsserts();
        }
    }

    public void resetSoftAsserts() {
        if (sAssert == null) {
            return;
        } else {
            sAssert = null;
        }
    }

    public void failAndStopTest(String message) {
        markAsFailure(message);
        Assert.fail(message);
    }

    /**
     * Verify For Equal
     *
     * @param actual
     * @param expected
     * @param message
     * @param node
     * @throws IOException
     */
    public boolean verifyEqual(Object actual, Object expected, String message, ExtentTest node, boolean... takeScreenShot) throws IOException {
        String code[][] = {{"Verify", message}, {"Actual", actual.toString()}, {"Expected", expected.toString()}};
        Markup m = MarkupHelper.createTable(code);

        boolean isEqual = false;
        boolean takeSnap = takeScreenShot.length > 0 ? takeScreenShot[0] : true;
        if (actual instanceof BigDecimal && expected instanceof BigDecimal) {
            BigDecimal act = (BigDecimal) actual;
            BigDecimal exp = (BigDecimal) expected;
            isEqual = (act.compareTo(exp) == 0);
        } else if (actual instanceof Integer && expected instanceof Integer) {
            isEqual = actual == expected;
        } else if (actual instanceof String && expected instanceof String) {
            isEqual = actual.equals(expected);
        } else if (actual instanceof Boolean && expected instanceof Boolean) {
            isEqual = actual == expected;
        }

        if (isEqual) {
            node.pass(m);
            if (takeSnap)
                node.pass("", MediaEntityBuilder.createScreenCaptureFromPath(ScreenShot.captureScreen(driver)).build());

            return true;
        } else {
            node.fail(m);
            if (takeSnap)
                node.fail("", MediaEntityBuilder.createScreenCaptureFromPath(ScreenShot.captureScreen(driver)).build());

            markAsFailure("Failed to verify for equality!");
        }
        return false;
    }

    public boolean verifyContains(String actual, String expected, String message, ExtentTest node, boolean... takeScreenShot) throws IOException {
        String code[][] = {{"Verify", message}, {"Actual", actual}, {"Expected", expected}};
        Markup m = MarkupHelper.createTable(code);
        boolean takeSnap = takeScreenShot.length > 0 ? takeScreenShot[0] : true;

        if (actual.contains(expected)) {
            node.pass(m);
            if (takeSnap)
                node.pass("", MediaEntityBuilder.createScreenCaptureFromPath(ScreenShot.captureScreen(driver)).build());

            return true;
        } else {
            node.fail(m);
            if (takeSnap)
                node.fail("", MediaEntityBuilder.createScreenCaptureFromPath(ScreenShot.captureScreen(driver)).build());

            markAsFailure("Failure: Verify Action message Contain:- " + expected);
        }
        return false;
    }

    public boolean verifyDateEqual(String actual, String expected, String message, ExtentTest node, boolean... takeScreenShot) throws IOException, ParseException {
        String code[][] = {{"Verify", message}, {"Actual", actual}, {"Expected", expected}};
        Markup m = MarkupHelper.createTable(code);

        boolean takeSnap = takeScreenShot.length > 0 ? takeScreenShot[0] : true;

        SimpleDateFormat sdfo = new SimpleDateFormat("dd/MM/yyyy");
        Date d1 = sdfo.parse(actual);
        Date d2 = sdfo.parse(expected);
        if (d1.compareTo(d2) == 0) {
            node.pass(m);
            if (takeSnap)
                node.pass("", MediaEntityBuilder.createScreenCaptureFromPath(ScreenShot.captureScreen(driver)).build());

            return true;
        } else {
            node.fail(m);
            if (takeSnap)
                node.fail("", MediaEntityBuilder.createScreenCaptureFromPath(ScreenShot.captureScreen(driver)).build());

            markAsFailure("Failed to verify for equality!");
        }
        return false;
    }


    /**
     * Get Action Message
     *
     * @return
     */
    public String getNotificationMessage() {
        try {
            return wait.until(ExpectedConditions.elementToBeClickable(driver.findElement(By.className("slds-notify__content")))).getText();
        } catch (Exception e) {
            return null;
        }
    }

    public String getToasterNotification() {
        return wait.until(ExpectedConditions.elementToBeClickable(driver.findElement(By.cssSelector(".forceActionsText.toastMessage")))).getText();
    }

    public String getErrorMessage() {
        return wait.until(ExpectedConditions.elementToBeClickable(driver.findElement(By.className("errorsList")))).getText();
    }


    /**
     * Verify for error message
     *
     * @param expectedCode - expected code as present in Property resource bundle
     * @param message      - User defined message to describe the step verifiction
     * @param node         - Extent test, to which the verification logs to be attached
     * @return
     * @throws Exception
     */
    public boolean verifyErrorMessage(String expectedCode, String message, ExtentTest node) throws Exception {
        String expectedMessage = MessageReader.getMessage(expectedCode, null);
        String actualMessage = getErrorMessage();

        String code[][] = {{"Verify", message}, {"Actual", actualMessage.toString()}, {"Expected", expectedMessage.toString()}};
        Markup m = MarkupHelper.createTable(code);

        if (actualMessage.contains(expectedMessage)) {
            node.pass(m);
            node.pass("", MediaEntityBuilder.createScreenCaptureFromPath(ScreenShot.captureScreen(driver)).build());
            return true;
        } else {
            node.fail(m);
            node.fail("", MediaEntityBuilder.createScreenCaptureFromPath(ScreenShot.captureScreen(driver)).build());
            markAsFailure("Failure: Verify Action message Contain:- " + expectedMessage);
            return false;
        }
    }

    public void raiseExceptionAndStop(Exception e, ExtentTest node) throws IOException {
        node.fail(e);
        node.fail("", MediaEntityBuilder.createScreenCaptureFromPath(ScreenShot.captureScreen(driver)).build());
        e.printStackTrace();
        System.err.print("Stopping the execution, as an Exception has been Raised, Refer Reports for More Details!");
        finalizeSoftAsserts();
        Assert.fail(e.getMessage());
    }

    public void raiseExceptionAndContinue(Exception e, ExtentTest node) throws IOException {
        node.fail(e);
        node.addScreenCaptureFromPath(ScreenShot.captureScreen(driver));
        e.printStackTrace();
        System.out.print("Refer Reports for More Details!");
    }


}

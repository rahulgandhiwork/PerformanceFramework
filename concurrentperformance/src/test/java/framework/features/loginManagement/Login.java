package framework.features.loginManagement;


import com.aventstack.extentreports.ExtentTest;
import framework.pageObjects.login.Login_pg1;
import framework.utility.common.AssertionParallel;
import framework.utility.globalConst.ConfigInput;
import framework.utility.globalConst.Constants;
import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.awt.*;
import java.awt.datatransfer.Clipboard;
import java.awt.datatransfer.StringSelection;
import java.awt.event.KeyEvent;

public class Login {
    private ExtentTest pNode;
    private WebDriver driver;
    private AssertionParallel assertion;

    public Login(WebDriver driver, ExtentTest t1) {
        this.driver = driver;
        this.pNode = t1;
        assertion = new AssertionParallel(driver, t1);
    }

    public void login(String url) throws Exception {
        try {
            driver.get(url);
            pNode.info("Open Application, URL: " + url);
            Thread.sleep(Constants.MAX_WAIT_TIME);
            Login_pg1 p1 = new Login_pg1(driver, pNode);
            p1.setUserName(ConfigInput.loginId);
            p1.setPassword(ConfigInput.loginPassword);
            p1.clickSubmit();
            Thread.sleep(Constants.MAX_WAIT_TIME);

        } catch (Exception e) {
            assertion.raiseExceptionAndStop(e, pNode);
        }
    }

    public void loginSilk(String url, String userName, String password) throws Exception {
        try {
            driver.get(url);
            WebDriverWait wait = new WebDriverWait(driver, 15);
            if (ConfigInput.proceedUnSafely) {
                wait.until(ExpectedConditions.elementToBeClickable(By.id("details-button"))).click();
                wait.until(ExpectedConditions.elementToBeClickable(By.id("proceed-link"))).click();
            }

            pNode.info("Open Application, URL: " + url);
            pNode.info("Login as: " + userName);
            Thread.sleep(1500);

            if (ConfigInput.useSSO) {
                Login_pg1 p1 = new Login_pg1(driver, pNode);
                p1.clickOnSSOUser(userName);
            } else {
                StringSelection stringSelection = new StringSelection(userName);
                Clipboard clipboard = Toolkit.getDefaultToolkit().getSystemClipboard();
                clipboard.setContents(stringSelection, stringSelection);
                Robot rb = new Robot();
                Thread.sleep(500);

                org.openqa.selenium.Dimension d = new Dimension(800, 480);
                driver.manage().window().setSize(d);
                driver.manage().window().maximize();
                rb.keyPress(KeyEvent.VK_CONTROL);
                rb.keyPress(KeyEvent.VK_V);
                rb.keyRelease(KeyEvent.VK_V);
                rb.keyRelease(KeyEvent.VK_CONTROL);
                Thread.sleep(300);

                stringSelection = new StringSelection(password);
                clipboard = Toolkit.getDefaultToolkit().getSystemClipboard();
                clipboard.setContents(stringSelection, stringSelection);

                driver.manage().window().setSize(d);
                driver.manage().window().maximize();
                rb.keyPress(KeyEvent.VK_TAB);
                rb.keyPress(KeyEvent.VK_CONTROL);
                rb.keyPress(KeyEvent.VK_V);
                rb.keyRelease(KeyEvent.VK_V);
                rb.keyRelease(KeyEvent.VK_CONTROL);
                Thread.sleep(300);
                driver.manage().window().setSize(d);
                driver.manage().window().maximize();
                rb.keyPress(KeyEvent.VK_TAB);
                rb.keyPress(KeyEvent.VK_ENTER);
            }


        } catch (Exception e) {
            assertion.raiseExceptionAndStop(e, pNode);
        }
    }

}

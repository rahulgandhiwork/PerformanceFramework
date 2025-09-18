package framework.pageObjects.login;

import com.aventstack.extentreports.ExtentTest;
import framework.pageObjects.PageInitParallel;
import framework.utility.common.DateAndTime;
import framework.utility.globalConst.Constants;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class  Login_pg1 extends PageInitParallel {

    private static WebDriverWait tWait;

    @FindBy(id = "Uid")
    WebElement userName;

    @FindBy(id = "Pwd")
    WebElement passWord;

    @FindBy(id = "3054")
    WebElement btnSubmit;

    @FindBy(id = "id_mstr225")
    WebElement btnRunDocument;

    @FindBy(id = "mstr137")
    WebElement selBrand;

    @FindBy(css = "[nm ='FooterPanel']")
    WebElement footer;

    public void clickOnSSOUser(String userName) {
        WebElement elem = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//div[contains(text(), '" + userName + "')]/ancestor::div[1]")));
        clickOnElement(elem, "SSO user: " + userName);
    }

    public void clickOnPerformanceLink() {
        WebElement elem = wait.until(ExpectedConditions.elementToBeClickable(footer))
                .findElement(By.cssSelector("[src='../Images/Novartis/navigation/Performance-inactive.png']"));
        clickOnElement(elem, "Performance Link");
        try {
            Thread.sleep(5000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }

    public void clickOnCustomerLink() {
        WebElement elem = wait.until(ExpectedConditions.elementToBeClickable(footer))
                .findElement(By.cssSelector("[src='../Images/Novartis/navigation/Customer-inactive.png"));
        clickOnElement(elem, "Performance Link");
        try {
            Thread.sleep(5000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }

    public void clickOnGeographyLink() {
        WebElement elem = wait.until(ExpectedConditions.elementToBeClickable(footer))
                .findElement(By.cssSelector("[src='../Images/Novartis/navigation/Geography-inactive.png"));

        clickOnElement(elem, "Performance Link");
        try {
            Thread.sleep(5000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }

    public boolean isNovartisPageOpen() {
        try {
            tWait.until(ExpectedConditions.elementToBeClickable(selBrand));
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    public void clickOnRunDocument() {
        clickOnElement(btnRunDocument, "Run Document");
    }

    public void setUserName(String name) {
        setText(userName, name, "UserName");
    }

    public void takeTimeSnap(String message) {
        pageInfo.info(message + ": " + DateAndTime.getTimeStamp(0).toString());
    }

    public void setPassword(String password) {
        setText(passWord, password, "UserName");
    }

    public void clickSubmit() {
        clickOnElement(btnSubmit, "Submit");
    }

    public Login_pg1(WebDriver driver, ExtentTest t1) {
        super(driver, t1);
        tWait = new WebDriverWait(driver, Constants.EXPLICIT_WAIT_TIME);
    }

}

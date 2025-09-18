package framework.features.navApp;

import com.aventstack.extentreports.ExtentTest;
import framework.pageObjects.PageInitParallel;
import framework.utility.globalConst.Constants;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class TopMenuClassic extends PageInitParallel {
    @FindBy(linkText = "Switch to Salesforce Classic")
    WebElement linkSwitchToClassic;
    @FindBy(linkText = "Log Out")
    WebElement linkLogOut;
    @FindBy(linkText = "Switch to Lightning Experience")
    WebElement linkSwitchToLightningExperience;
    @FindBy(css = "[data-aura-class='forceSocialPhoto']")
    WebElement profileIcon;
    @FindBy(className = "allTabsArrow")
    WebElement linkAllTabs;

    @FindBy(xpath = "//span[contains(text(), 'Excel')]")
    WebElement exportToExcel;

    @FindBy(id = "mstrHamburger")
    WebElement moreOptions;

    @FindBy(css = "[cmdid='export']")
    WebElement linkExport;

    @FindBy(css = ".mstrAccountName")
    WebElement mstrAccountName;

    @FindBy(css = ".logout")
    WebElement linkLogout;

    @FindBy(css = ".mstrPanelBody")
    WebElement mstrPanelBody;

    public void clickOnLogout(){
        clickOnElement(mstrAccountName, "mstrAccountName");
        clickOnElement(linkLogout, "Log Out");
    }

    public String getLogOutMessage(){
        if(mstrPanelBody.isDisplayed())
            return getText(mstrPanelBody);

        return null;
    }


    public void clickOnMoreOptions(){
        clickOnElement(moreOptions, "More Options");
    }
    public void clickOnExport(){
        clickOnElement(linkExport, "Export");
    }

    public void clickOnExportAsExcel(){
        clickOnElement(exportToExcel, "Export as Excel");
    }

    private WebDriver driver;

    public TopMenuClassic(WebDriver driver, ExtentTest t1) {
        super(driver, t1);
    }

    public static TopMenuClassic init(WebDriver driver, ExtentTest t1) {
        return new TopMenuClassic(driver, t1);
    }

    public void clickOnAllTabs() {
        clickOnElement(linkAllTabs, "All Tabs");
    }


    public void openDataManagementIC() throws Exception {
        clickOnAllTabs();
        WebElement elem = wait.until(ExpectedConditions.elementToBeClickable(By.linkText("Data Management")));
        clickOnElement(elem, "Data Management");
        Thread.sleep(Constants.MAX_WAIT_TIME);
    }

    public void openSalesCreditingIC() throws Exception {
        clickOnAllTabs();
        WebElement elem = wait.until(ExpectedConditions.elementToBeClickable(By.linkText("Sales Crediting")));
        clickOnElement(elem, "Sales Crediting");
        Thread.sleep(Constants.MAX_WAIT_TIME);
    }

    public void openReportSetupIC() throws Exception {
        clickOnAllTabs();
        WebElement elem = wait.until(ExpectedConditions.elementToBeClickable(By.linkText("Report Setup")));
        clickOnElement(elem, "Report Setup");
        Thread.sleep(Constants.MAX_WAIT_TIME);
    }

    public void switchToClassicMode() throws Exception {
        if (elementIsDisplayed(linkSwitchToLightningExperience)) {
            pageInfo.info("Classic mode is already ON!");
        } else {
            clickOnElement(profileIcon, "Profile Icon");
            clickOnElementUsingJs(linkSwitchToClassic, "Switch To Classic", driver);
        }
    }
}

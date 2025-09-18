package framework.pageObjects;

import com.aventstack.extentreports.ExtentTest;
import framework.utility.common.Utils;
import framework.utility.globalConst.ConfigInput;
import framework.utility.globalConst.Constants;
import framework.utility.propertiesManager.MessageReader;
import org.openqa.selenium.*;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.concurrent.TimeUnit;
import java.util.function.Function;

/*
Base Class for parallel Execution
 */
public class PageInitParallel {
    protected WebDriver driver;
    protected WebDriverWait wait;
    protected WebDriverWait longWait;
    protected ExtentTest pageInfo;
    protected Actions actions;
    protected JavascriptExecutor js;

    public PageInitParallel(WebDriver driver, ExtentTest t1) {
        pageInfo = t1;
        this.driver = driver;
        wait = new WebDriverWait(driver, Constants.EXPLICIT_WAIT_TIME);
        longWait = new WebDriverWait(driver, 25);
        actions = new Actions(driver);
        PageFactory.initElements(driver, this);
    }

    protected String getText(WebElement element) {
        return wait.until(ExpectedConditions.elementToBeClickable(element)).getText();
    }

    protected void logInfo(String info) {
        System.out.println(info); //todo add logger for log.js
        pageInfo.info(info); // log for Extent Report
    }

    protected WebElement setTextInInputFieldWhereReferenceIsSpan(WebElement parentElement, String key, String value, String fieldName) {
        String labelName = MessageReader.getLabel(key, null);

        WebElement elem = wait.until(ExpectedConditions.elementToBeClickable(
                parentElement.findElement(By.xpath(".//span[contains(text(), '" + labelName + "')]/ancestor::div[1]//input[1]"))));

        setText(elem, value, fieldName);
        return elem;
    }

    protected WebElement setTextInTextAreaReferenceIsSpan(WebElement parentElement, String key, String value, String fieldName) {
        String labelName = MessageReader.getLabel(key, null);
        WebElement elem = wait.until(ExpectedConditions.elementToBeClickable(
                parentElement.findElement(By.xpath(".//span[contains(text(), '" + labelName + "')]/ancestor::div[1]//textarea[1]"))));

        setText(elem, value, fieldName);
        return elem;
    }

    protected void clickOnElementWhereReferenceIsSpan(WebElement parentElement, String key, String fieldName) {
        String labelName = MessageReader.getLabel(key, null);

        // get the Id from the Label
        String elemId = wait.until(ExpectedConditions.elementToBeClickable(
                parentElement.findElement(By.xpath(".//span[contains(text(), '" + labelName + "')]/parent::*")))).getAttribute("for");

        // set Text
        clickOnElement(wait.until(ExpectedConditions.elementToBeClickable(By.id(elemId))), fieldName);
    }

    protected void checkInputCheckboxWhereReferenceIsSpan(WebElement parentElement, String key, String fieldName) {
        String labelName = MessageReader.getLabel(key, null);

        WebElement checkBox = wait.until(ExpectedConditions.elementToBeClickable(
                parentElement.findElement(By.xpath(".//span[contains(text(), '" + labelName + "')]/ancestor::div[1]//input[1]"))));

        if (!checkBox.isSelected()) {
            clickOnElement(checkBox, "Enable CheckBox " + fieldName);
        } else {
            pageInfo.info("Checkbox " + labelName + " is already selected");
        }
    }

    protected void unCheckInputCheckboxWhereReferenceIsSpan(WebElement parentElement, String key, String fieldName) {
        String labelName = MessageReader.getLabel(key, null);

        WebElement checkBox = wait.until(ExpectedConditions.elementToBeClickable(
                parentElement.findElement(By.xpath(".//span[contains(text(), '" + labelName + "')]/ancestor::div[1]//input[1]"))));

        if (checkBox.isSelected()) {
            clickOnElement(checkBox, "Enable CheckBox " + fieldName);
        } else {
            pageInfo.info("Checkbox " + labelName + " is already Un Checked");
        }
    }

    protected void clickOnEditUsingLabelName(WebElement parentElement, String key, String fieldName) {
        String labelName = MessageReader.getLabel(key, null);

        WebElement elem = wait.until(ExpectedConditions.elementToBeClickable(
                parentElement.findElement(By.xpath(".//span[contains(text(), '" + labelName + "')]/ancestor::div[1]//button[1]"))));

        clickOnElement(elem, fieldName);
    }

    protected void setDate(WebElement parentElement, String key, String value, String fieldName) {
        String labelName = MessageReader.getLabel(key, null);

        // get the Id from the Label
        WebElement elem = wait.until(ExpectedConditions.elementToBeClickable(
                parentElement.findElement(By.xpath(".//span[contains(text(), '" + labelName + "')]/ancestor::div[1]//input[1]"))));

        // set Text
        setText(elem, value, fieldName);
    }

    protected WebElement getElementWhereReferenceIsLabelInClassicMode(String key) {
        String labelName = MessageReader.getLabel(key, null);

        // get the Id from the Label
        String elemId = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//label[contains(text(), '" + labelName + "')]"))).getAttribute("for");

        // set Text
        return wait.until(ExpectedConditions.elementToBeClickable(By.id(elemId)));
    }

    /**
     * select from a combo box, target Element is a div and reference element is the label
     *
     * @param parentElement
     * @param key           - Label key mentioned in label.bundles
     * @param value         - value to be selected
     * @return
     */
    protected WebElement selectFromLightningComboWhereReferenceIsLabel(WebElement parentElement, String key, String value, String fieldName) {
        String labelName = MessageReader.getLabel(key, null);
        WebElement elem = wait.until(ExpectedConditions.elementToBeClickable(
                parentElement.findElement(By.xpath(".//label[contains(text(), '" + labelName + "')]/ancestor::div[1]/lightning-combobox[1]//input"))));

        elem.sendKeys(value); // set the combo box text as the value
        Utils.scrollToBottomOfPage(); // Scroll to the bottom of page, the comb box list may be large
        WebElement link = wait.until(ExpectedConditions.elementToBeClickable(By.linkText(value)));
        clickOnElement(link, value);
        return elem;
    }

    protected WebElement selectFromInputWhereReferenceIsSpan(WebElement parentElement, String key, String value, String fieldName) {
        String labelName = MessageReader.getLabel(key, null);

        WebElement elem = wait.until(ExpectedConditions
                .elementToBeClickable(parentElement.findElement(By.xpath(".//span[contains(text(), '" + labelName + "')]/ancestor::div[1]"))));

        clickOnElement(elem, "Div-" + fieldName); // click on div, so that select options are shown
        WebElement link = wait.until(ExpectedConditions.elementToBeClickable(By.linkText(value))); // get the Link Object as Select Option
        clickOnElement(link, fieldName);
        return elem;
    }

    protected WebElement selectFromSelectBoxWhereReferenceIsSpan(WebElement parentElement, String key, String value, String fieldName) {
        String labelName = MessageReader.getLabel(key, null);
        WebElement elem = wait.until(ExpectedConditions.elementToBeClickable(
                parentElement.findElement(By.xpath(".//span[contains(text(), '" + labelName + "')]/ancestor::div[1]/select[1]"))));

        selectVisibleText(elem, value, fieldName);

        return elem;
    }

    protected WebElement selectFromSelectBoxUsingPartialTextWhereReferenceIsSpan(WebElement parentElement, String key, String value, String fieldName) {
        String labelName = MessageReader.getLabel(key, null);
        WebElement elem = wait.until(ExpectedConditions.elementToBeClickable(
                parentElement.findElement(By.xpath(".//span[contains(text(), '" + labelName + "')]/ancestor::div[1]/select[1]"))));

        selectPartialVisibleText(elem, value, fieldName);
        return elem;
    }

    protected void setText(WebElement elem, String text, String elementName) {

        try {
            wait.until(ExpectedConditions.elementToBeClickable(elem)).clear();
            Thread.sleep(ConfigInput.additionalWaitTime);
            elem.sendKeys(text);
            logInfo("set " + elementName + "'s text as '" + text + "'");

        } catch (Exception e) {
            pageInfo.warning("Exception Occurred: " + e.getMessage());
            pageInfo.info("Retry Set Text");
            try {
                Thread.sleep(Constants.MAX_WAIT_TIME);
            } catch (InterruptedException ex) {
                ex.printStackTrace();
            }

            wait.until(ExpectedConditions.elementToBeClickable(elem)).clear();
            elem.sendKeys(text);
            logInfo("set " + elementName + "'s text as '" + text + "'");

            try {
                Thread.sleep(ConfigInput.additionalWaitTime);
            } catch (InterruptedException ex) {
                ex.printStackTrace();
            }
        }
    }

    protected boolean selectVisibleText(WebElement elem, String text, String elementName) {
        Select sel = null;
        try {
            wait.until(ExpectedConditions.elementToBeClickable(elem));
            sel = new Select(elem);
            sel.selectByVisibleText(text);
            Thread.sleep(ConfigInput.additionalWaitTime);
            logInfo("select from " + elementName + ". Selected text '" + text + "'");
            return true;
        } catch (Exception e) {
            try {
                Thread.sleep(Constants.MAX_WAIT_TIME);
                pageInfo.warning("Exception Occurred: " + e.getMessage());
                pageInfo.info("Retry Selecting By Visible Text");
                wait.until(ExpectedConditions.elementToBeClickable(elem));
                sel = new Select(elem);
                sel.selectByVisibleText(text);
                Thread.sleep(ConfigInput.additionalWaitTime);
                logInfo("select from " + elementName + ". Selected text '" + text + "'");
                return true;
            } catch (Exception e1) {
                pageInfo.fail("Exception Occurred: " + e1.getMessage());
                logInfo("Failed select from " + elementName + ". Selected text '" + text + "'");
            }
        }
        return false;
    }

    protected void selectPartialVisibleText(WebElement elem, String text, String elementName) {
        Select sel = new Select(elem);
        try {
            wait.until(ExpectedConditions.elementToBeClickable(elem));

            List<WebElement> optionsInnerText = sel.getOptions();
            for (WebElement optionText : optionsInnerText) {
                String textContent = optionText.getAttribute("textContent");
                if (textContent.toLowerCase().contains(text.toLowerCase())) {
                    logInfo("select from " + elementName + ". Selected text '" + text + "'");
                    optionText.click();
                    break;
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
            logInfo("select from " + elementName + ". Selected text '" + text + "'");
        }
    }


    protected void clickOnElement(WebElement elem, String elementName) {
        try {
            wait.until(ExpectedConditions.elementToBeClickable(elem));
            Thread.sleep(ConfigInput.additionalWaitTime);
            elem.click();
            logInfo("Click on " + elementName);
        } catch (Exception e) {
            pageInfo.warning("Exception Occurred: " + e.getMessage());
            pageInfo.info("Retry Clicking");

            try {
                Thread.sleep(5000);
            } catch (Exception ex) {
                ex.printStackTrace();
            }

            wait.until(ExpectedConditions.elementToBeClickable(elem));
            elem.click();

            try {
                Thread.sleep(ConfigInput.additionalWaitTime);
            } catch (InterruptedException ex) {
                ex.printStackTrace();
            }

            logInfo("Click on " + elementName);
        }
    }

    private void waitSelectOptionText(Select select, String text) {
        new FluentWait<WebDriver>(driver)
                .withTimeout(8, TimeUnit.SECONDS)
                .pollingEvery(500, TimeUnit.MILLISECONDS)
                .ignoring(NoSuchElementException.class)
                .ignoring(TimeoutException.class)
                .until(new Function<WebDriver, Boolean>() {
                    public Boolean apply(WebDriver d) {
                        return (getOptionText(select).contains(text));
                    }
                });
    }

    protected List<String> getOptionText(Select sel) {
        List<WebElement> we = sel.getOptions();
        List<String> ls = new ArrayList<String>();
        for (WebElement a : we) {
            if (!a.getText().equals("Select")) {
                ls.add(a.getText().trim());
            }
        }
        return ls;
    }

    protected void setTextUsingJs(WebElement elem, String text, String elementName, WebDriver driver) {
        try {
            JavascriptExecutor js = (JavascriptExecutor) driver;
            wait.until(ExpectedConditions.elementToBeClickable(elem)).clear();
            js.executeScript("arguments[0].value='" + text + "';", elem);
            Thread.sleep(ConfigInput.additionalWaitTime);
            logInfo("set " + elementName + "'s text as '" + text + "'");
        } catch (Exception e) {
            pageInfo.fail("Failed to set " + text + " for " + elementName);
            pageInfo.error(e.toString());
            e.printStackTrace();
        }
    }

    protected void selectValue(WebElement elem, String value, String elementName) {
        Select sel = null;
        try {
            wait.until(ExpectedConditions.elementToBeClickable(elem));
            sel = new Select(elem);
            waitSelectOptionValue(sel, value);
            sel.selectByValue(value);
            Thread.sleep(ConfigInput.additionalWaitTime);
            logInfo("Select from :" + elementName + " . Selected value : '" + value + "'");
        } catch (Exception e) {
            wait.until(ExpectedConditions.elementToBeClickable(elem));
            pageInfo.warning("Exception Occurred: " + e.getMessage());
            pageInfo.info("Retry Selecting By Value");
            waitSelectOptionValue(sel, value);
            sel.selectByValue(value);

            try {
                Thread.sleep(ConfigInput.additionalWaitTime);
            } catch (InterruptedException ex) {
                ex.printStackTrace();
            }

            logInfo("select from " + elementName + ". Selected value '" + value + "'");
        }
    }

    protected void selectIndex(WebElement elem, int index, String elementName) {
        Select sel = null;
        try {
            wait.until(ExpectedConditions.elementToBeClickable(elem));
            sel = new Select(elem);
            Thread.sleep(ConfigInput.additionalWaitTime);
            sel.selectByIndex(index);
            logInfo("Select from " + elementName + ". Selected index: '" + index + "'");
        } catch (Exception e) {
            pageInfo.warning("Exception Occurred: " + e.getMessage());
            pageInfo.info("Retry Selecting By Index");
            wait.until(ExpectedConditions.elementToBeClickable(elem));
            sel = new Select(elem);
            sel.selectByIndex(index);
            logInfo("Select from " + elementName + ". Selected index: '" + index + "'");
        }
    }

    protected void clickOnElementUsingJs(WebElement elem, String elementName, WebDriver driver) throws Exception {
        try {
            Thread.sleep(Constants.MAX_WAIT_TIME);
            js = (JavascriptExecutor) driver;
            wait.until(ExpectedConditions.elementToBeClickable(elem));
            js.executeScript("arguments[0].click();", elem);
            Thread.sleep(ConfigInput.additionalWaitTime);
            logInfo("Click on " + elementName + " using Js");
            Thread.sleep(Constants.MAX_WAIT_TIME);
        } catch (Exception e) {
            pageInfo.fail("Failed to Click on " + elementName);
            pageInfo.error(e.toString());
            e.printStackTrace();
        }
    }


    /**
     * Get Table Data - this method is very useful to get a simple webtable data in a useful format
     *
     * @param table         [webelement] - table
     * @param primaryKey    [int] column index that has to referred as primary key
     * @param excludeRow    [int] list of rows that need to be excluded
     * @param excludeColumn [int] list of columns that need to be excluded
     * @return [HashMap<String, HashMap < String, String>>] table data
     * ex. List<Integer> excludeRow = new ArrayList<>(), excludeColumn = new ArrayList<>();
     * excludeRow.add(0); // exclude first Row
     * excludeRow.add(-1); // exclude last row
     * excludeColumn.add(0); // exclude first column
     * // usage
     * HashMap<String, HashMap<String, String>> data = getTableData(this.tableBarUser, 2, excludeRow, excludeColumn);
     */
    protected HashMap<String, HashMap<String, String>> getTableData(WebElement table, int primaryKey, List<Integer> excludeRow, List<Integer> excludeColumn) {
        HashMap<String, HashMap<String, String>> data = new HashMap<>();

        // get header list
        List<String> headerList = getHeaderList(table);

        // get number of rows
        int tableRow = table.findElements(By.tagName("tr")).size();

        // iterate for each row and get corresponding values for the headers
        // exclude rows - excludeRow
        // exclude columns - excludeColumn
        for (int j = 1; j < tableRow; j++) {// excluding first row assuming it as header
            int bottonRowIndex = j - tableRow;
            if (excludeRow.contains(j) || excludeRow.contains(bottonRowIndex)) {
                continue;
            }

            int row = j + 1;
            String key = table.findElement(By.xpath(".//tr[" + row + "]/td[" + primaryKey + "]")).getText().trim();
            HashMap<String, String> rowData = new HashMap<>();
            for (int i = 0; i < headerList.size(); i++) {
                int column = i + 1;

                if (excludeColumn.contains(i)) {
                    continue;
                }

                // start forming the hash map
                String header = headerList.get(i);
                String cellVal = table.findElement(By.xpath(".//tr[" + row + "]/td[" + column + "]")).getText().trim().toString();
                rowData.put(header, cellVal);
            }
            data.put(key, rowData);
        }
        return data;
    }

    /**
     * Get header index
     *
     * @param table
     * @param headerName
     * @return
     */
    protected int getHeaderIndex(WebElement table, String headerName) {
        List<WebElement> headerList;

        if (table.findElements(By.tagName("th")).size() > 0) {
            headerList = table.findElement(By.xpath(".//tr/th[contains(text(), '" + headerName + "')]/parent::tr[1]")).findElements(By.tagName("th"));
        } else {
            headerList = table.findElement(By.xpath(".//tr/td[contains(text(), '" + headerName + "')]/parent::tr[1]")).findElements(By.tagName("td"));
        }

        int i = 1;
        for (WebElement elem : headerList) {
            if (elem.getText().trim().equals(headerName)) {
                return i;
            }
            i++;
        }
        return 0;
    }

    private List<String> getHeaderList(WebElement table) {
        List<WebElement> headerElements;
        List<String> headerList = new ArrayList<>();
        if (table.findElements(By.tagName("th")).size() > 0) {
            headerElements = table.findElements(By.tagName("th"));
        } else {
            headerElements = table.findElements(By.className("xyz")); // todo, need to make generic
        }

        for (WebElement header : headerElements) {
            headerList.add(header.getText());
        }
        return headerList;
    }

    /**
     * fluent Wait for a select box to load, with option specific value
     *
     * @param select - Select
     * @param value  - option Value
     */
    private void waitSelectOptionValue(Select select, String value) {
        new FluentWait<WebDriver>(driver)
                .withTimeout(8, TimeUnit.SECONDS)
                .pollingEvery(100, TimeUnit.MILLISECONDS)
                .ignoring(NoSuchElementException.class)
                .until(new Function<WebDriver, Boolean>() {
                    public Boolean apply(WebDriver d) {
                        return (getOptionValues(select).contains(value));
                    }


                });
    }

    protected boolean elementIsDisplayed(WebElement elem) {
        try {
            wait.until(ExpectedConditions.visibilityOf(elem));
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    protected boolean elementIsEnabled(WebElement elem) {
        try {
            wait.until(ExpectedConditions.visibilityOf(elem));
            return elem.isEnabled();
        } catch (Exception e) {
            return false;
        }
    }

    protected boolean elementIsChecked(WebElement elem) {
        try {
            String checked = wait.until(ExpectedConditions.visibilityOf(elem)).getAttribute("checked");
            if (checked == null)
                return false;
            else if (checked.equalsIgnoreCase("true"))
                return true;
            else
                return false;
        } catch (Exception e) {
            System.out.println("some error!");
            return false;
        }
    }

    protected List<String> getOptions(WebElement elem) {
        Select sel = new Select(elem);
        List<WebElement> we = sel.getOptions();
        List<String> ls = new ArrayList<String>();
        for (WebElement a : we) {
            if (!a.getText().equals("Select")) {
                ls.add(a.getText());
            }
        }
        return ls;
    }

    /**
     * Get values of the options available for a slect box
     *
     * @param sel - Select
     * @return
     */
    protected List<String> getOptionValues(Select sel) {
        List<WebElement> we = sel.getOptions();
        List<String> ls = new ArrayList<String>();
        for (WebElement a : we) {
            if (!a.getText().equals("Select")) {
                ls.add(a.getAttribute("value"));
            }
        }
        return ls;
    }

    protected List<String> getOptionValues(WebElement element) {
        Select sel = new Select(element);
        List<WebElement> we = sel.getOptions();
        List<String> ls = new ArrayList<String>();
        for (WebElement a : we) {
            if (!a.getText().equalsIgnoreCase("Select")) {
                ls.add(a.getAttribute("value"));
            }
        }
        return ls;
    }

    protected List<String> getOptionText(WebElement elem) {
        try {
            Thread.sleep(ConfigInput.additionalWaitTime);
        } catch (Exception e) {
            e.printStackTrace();
        }
        Select sel = new Select(elem);
        List<WebElement> we = sel.getOptions();
        List<String> ls = new ArrayList<String>();
        for (WebElement a : we) {
            if (!a.getText().equals("Select")) {
                ls.add(a.getText());
            }
        }
        return ls;
    }

    protected void selectCheckboxUsingLabelNameClassicView(String key) {
        String label = MessageReader.getLabel(key, null);
        String elemId = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//label[contains(text(), '" + label + "')]")))
                .getAttribute("for");
        WebElement elem = wait.until(ExpectedConditions.elementToBeClickable(By.id(elemId)));

        if (!elem.isSelected())
            clickOnElement(elem, "Select " + label);
        else
            pageInfo.info("Checkbox " + label + " is already selected");
    }


}
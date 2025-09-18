package scripts.novartisManagement;

import com.aventstack.extentreports.ExtentTest;
import com.opencsv.CSVReader;
import com.opencsv.CSVReaderBuilder;
import framework.dataEntity.User;
import framework.features.loginManagement.Login;
import framework.utility.common.AssertionParallel;
import framework.utility.common.DateAndTime;
import framework.utility.common.DriverFactory;
import framework.utility.common.Utils;
import framework.utility.globalConst.ConfigInput;
import framework.utility.globalConst.FilePath;
import framework.utility.globalVars.GlobalData;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import scripts.TestInit;

import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.sql.Timestamp;
import java.util.HashMap;
import java.util.List;
import java.util.concurrent.TimeUnit;

public class Ten_ConcurrentSession_Test extends TestInit {


    @BeforeClass(alwaysRun = true)
    public void startTest() {
        Utils.clearCsv(FilePath.fileAppLoadTime);
    }

    @AfterClass(alwaysRun = true)
    public void endTest() throws IOException {
        averageThePageLoadTime();
    }

    @Test(priority = 1)
    public void thread1() throws Exception {
        User user = GlobalData.userList.get(0);
        if (!user.userName.equalsIgnoreCase("")) {
            performanceExportReport(1, user.userName, user.passWord, 200000);
        }

    }

    @Test(priority = 2)
    public void thread2() throws Exception {
        Thread.sleep(20000);
        User user = GlobalData.userList.get(1);
        if (!user.userName.equalsIgnoreCase("")) {
            performanceExportReport(2, user.userName, user.passWord, 180000);
        }
    }

    @Test(priority = 3)
    public void thread3() throws Exception {
        Thread.sleep(40000);
        User user = GlobalData.userList.get(2);
        if (!user.userName.equalsIgnoreCase("")) {
            performanceExportReport(3, user.userName, user.passWord, 160000);
        }
    }

    @Test(priority = 4)
    public void thread4() throws Exception {
        Thread.sleep(60000);
        User user = GlobalData.userList.get(3);
        if (!user.userName.equalsIgnoreCase("")) {
            performanceExportReport(4, user.userName, user.passWord, 140000);
        }
    }

    @Test(priority = 5)
    public void thread5() throws Exception {
        Thread.sleep(80000);
        User user = GlobalData.userList.get(4);
        if (!user.userName.equalsIgnoreCase("")) {
            performanceExportReport(5, user.userName, user.passWord, 120000);
        }
    }

    @Test(priority = 6)
    public void thread6() throws Exception {
        Thread.sleep(100000);
        User user = GlobalData.userList.get(5);
        if (!user.userName.equalsIgnoreCase("")) {
            performanceExportReport(6, user.userName, user.passWord, 100000);
        }
    }

    @Test(priority = 7)
    public void thread7() throws Exception {
        Thread.sleep(120000);
        User user = GlobalData.userList.get(6);
        if (!user.userName.equalsIgnoreCase("")) {
            performanceExportReport(7, user.userName, user.passWord, 80000);
        }
    }

    @Test(priority = 8)
    public void thread8() throws Exception {
        Thread.sleep(140000);
        User user = GlobalData.userList.get(7);
        if (!user.userName.equalsIgnoreCase("")) {
            performanceExportReport(8, user.userName, user.passWord, 60000);
        }
    }

    @Test(priority = 9)
    public void thread9() throws Exception {
        Thread.sleep(160000);
        User user = GlobalData.userList.get(8);
        if (!user.userName.equalsIgnoreCase("")) {
            performanceExportReport(9, user.userName, user.passWord, 40000);
        }
    }

    @Test(priority = 10)
    public void thread10() throws Exception {
        Thread.sleep(180000);
        User user = GlobalData.userList.get(9);
        if (!user.userName.equalsIgnoreCase("")) {
            performanceExportReport(10, user.userName, user.passWord, 20000);
        }
    }

    public static void performanceExportReport(int sessionNum, String userName, String password, int sync) throws Exception {
        ExtentTest t1 = pNode.createNode("PageLoadTest_Session_" + sessionNum, "PageLoadTest");
        AssertionParallel assertion = null;
        WebDriver driver = null;
        Login login = null;
        String wHandle = null;
        BufferedWriter out1 = null;
        try {
            driver = DriverFactory.createDriver();
            driver.manage().timeouts().implicitlyWait(12, TimeUnit.SECONDS);
            driver.manage().window().maximize();
            assertion = new AssertionParallel(driver, t1);
            WebDriverWait wait = new WebDriverWait(driver, 1);
            WebDriverWait homewait = new WebDriverWait(driver, 60);

            if (ConfigInput.browser.toLowerCase().equals("ie")) {
                // set the browser preference
                driver.get("edge://settings/content/notifications?search=notif");
                wait.until(ExpectedConditions.elementToBeClickable(By.id("permission-toggle-row"))).click();
                Utils.captureScreen(driver, t1);
            }

            // Login
            new Login(driver, t1).loginSilk(ConfigInput.appURL, userName, password);

            // check for login time
            if (ConfigInput.envName.equalsIgnoreCase("xiidra")) {
                homewait.until(ExpectedConditions.elementToBeClickable(By.xpath("//span[contains(text(), 'Home')]")));
            } else {
                homewait.until(ExpectedConditions.elementToBeClickable(By.cssSelector("[title='Home']")));
            }

            Utils.captureScreen(driver, t1);
            Timestamp tm1 = DateAndTime.getCurrentTimeStamp();
            Timestamp tm2 = null;

            for (int i = 0; i < 100; i++) {
                int containerSize = 0;
                if (ConfigInput.envName.equalsIgnoreCase("xiidra")) {
                    containerSize = driver.findElements(By.id("pRppgbh")).size();
                } else {
                    containerSize = driver.findElements(By.xpath("//span[contains(text(), 'LATEST DATA')]")).size();
                }

                if (containerSize == 1) {
                    // stop time, login successful, home page loaded, log to csv
                    tm2 = DateAndTime.getCurrentTimeStamp();
                    Thread.sleep(800);
                    Utils.captureScreen(driver, t1);
                    break;
                } else {
                    Thread.sleep(400);
                }
            }

            out1 = new BufferedWriter(new FileWriter(FilePath.fileAppLoadTime, true));
            if (tm2 != null) {
                String diff = DateAndTime.getTimeDifferenceInSeconds(tm1, tm2);
                t1.pass("Home: " + diff);
                out1.newLine();
                out1.write("Home" + "," + diff);
            } else {
                out1.newLine();
                out1.write("Login Inconsistent");
                t1.fail("login inconsistent");
            }


            Thread.sleep(sync);
            // next page
            if(ConfigInput.envName.equalsIgnoreCase("xiidra")) {
                xiidraPages(driver, wait, t1);
            }

            if(ConfigInput.envName.equalsIgnoreCase("nuero")) {
                nueroPages(driver, wait, t1);
            }


        } catch (Exception e) {
            markTestAsFailure(e, t1);
        } finally {
            out1.newLine();
            out1.close();
            driver.quit();
        }
        assertion.finalizeSoftAsserts();
    }

    public static void xiidraPages(WebDriver driver, WebDriverWait wait, ExtentTest t1) throws IOException {
        calculateMaxLoadForContainer(wait, driver,
                "Executive Summary",
                ConfigInput.executiveSummaryThresholdAccessor,
                ConfigInput.executiveSummaryThreshold, t1
        );
        calculateMaxLoadForContainer(wait, driver,
                "Demand and Adoption",
                ConfigInput.demandAdoptionThresholdAccessor,
                ConfigInput.demandAdoptionThreshold, t1
        );
        calculateMaxLoadForContainer(wait, driver,
                "Field Insights",
                ConfigInput.fieldInsightThresholdAccessor,
                ConfigInput.fieldInsightThreshold, t1
        );
        calculateMaxLoadForContainer(wait, driver,
                "Market Access",
                ConfigInput.marketAccessThresholdAccessor,
                ConfigInput.marketAccessThreshold, t1
        );
    }

    public static void nueroPages(WebDriver driver, WebDriverWait wait, ExtentTest t1) throws IOException {
        calculateMaxLoadForContainer(wait, driver,
                "Executive Summary",
                ConfigInput.executiveSummaryThresholdAccessor,
                ConfigInput.executiveSummaryThreshold, t1
        );
        calculateMaxLoadForContainer(wait, driver,
                "Demand Performance",
                ConfigInput.demandPerformanceThresholdAccessor,
                ConfigInput.demandPerformanceThreshold, t1
        );
        calculateMaxLoadForContainer(wait, driver,
                "Market Access",
                ConfigInput.marketAccessThresholdAccessor,
                ConfigInput.marketAccessThreshold, t1
        );
        calculateMaxLoadForContainer(wait, driver,
                "Field Insights",
                ConfigInput.fieldInsightThresholdAccessor,
                ConfigInput.fieldInsightThreshold, t1
        );
        calculateMaxLoadForContainer(wait, driver,
                "Adoption",
                ConfigInput.adoptionThresholdAccessor,
                ConfigInput.adoptionThreshold, t1
        );
    }

    private static void calculateMaxLoadForContainer(WebDriverWait wait, WebDriver driver, String linkName, String xpath, String threshold, ExtentTest node) throws IOException {
        int th = Integer.parseInt(threshold);
        BufferedWriter out1 = new BufferedWriter(new FileWriter(FilePath.fileAppLoadTime, true));
        try {
            Thread.sleep(3000);
            if(ConfigInput.envName.equalsIgnoreCase("xiidra") && linkName.equalsIgnoreCase("Executive Summary")){
                wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//div[contains(@style, 'xii_Executive Summary.jpg')]"))).click();
            }else{
                wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//div[contains(text(), '" + linkName + "')]"))).click();
            }

            Timestamp to = DateAndTime.getCurrentTimeStamp();
            // start Time log to csv
            Utils.captureScreen(driver, node);
            Thread.sleep(1000);
            Timestamp tn = null;
            for (int i = 0; i < 500; i++) {
                try {
                    int content = wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(By.xpath(xpath))).size();
                    //System.out.println(content);
                    if (content >= th) {
                        tn = DateAndTime.getCurrentTimeStamp();
                        Utils.captureScreen(driver, node);
                        break;
                    } else {
                        Thread.sleep(200);
                    }
                } catch (Exception e) {
                    Thread.sleep(200);
                }
            }

            if (tn != null) {
                String diff = DateAndTime.getTimeDifferenceInSeconds(to, tn);
                node.pass(linkName + ": " + diff);
                out1.newLine();
                out1.write(linkName + "," + diff);
            } else {
                node.fail(linkName + " failed to load");
            }
        } catch (Exception e) {
            node.error(e.getMessage());
            out1.newLine();
            out1.write("Test Failed due to Exception");
        } finally {
            out1.close();
        }
    }

    public static void averageThePageLoadTime() throws IOException {
        FileReader filereader = new FileReader(FilePath.fileAppLoadTime);
        // create csvReader object and skip first Line
        CSVReader csvReader = new CSVReaderBuilder(filereader).withSkipLines(1).build();
        List<String[]> allData = csvReader.readAll();

        HashMap<String, int[]> tMap = new HashMap<>();
        try {
            for (String[] row : allData) {
                String type = row[0];
                if (type.equalsIgnoreCase("") || type == null)
                    continue;

                int time = Integer.parseInt(row[1].toString().trim());
                if (!tMap.containsKey(type)) {
                    int[] arr = {time, 1};
                    tMap.put(type, arr);
                } else {
                    tMap.get(type)[0] = tMap.get(type)[0] + time;
                    tMap.get(type)[1] = tMap.get(type)[1] + 1;
                }
            }

            BufferedWriter out = new BufferedWriter(new FileWriter(FilePath.fileAppLoadTime, true));
            out.newLine();
            out.write("A v e r a g e   P a g e   L o a d   T i m e");
            out.newLine();
            out.write("-------------------------------------------");


            for (String key : tMap.keySet()) {
                out.newLine();
                double avg = tMap.get(key)[0] / tMap.get(key)[1];
                out.write(key + ": " + avg);
            }

            out.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

}

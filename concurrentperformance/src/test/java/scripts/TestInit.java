package scripts;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import framework.utility.common.DataFactory;
import framework.utility.common.Utils;
import framework.utility.globalConst.ConfigInput;
import framework.utility.globalConst.FilePath;
import framework.utility.reportManager.ExtentManager;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.testng.Assert;
import org.testng.ITestContext;
import org.testng.ITestResult;
import org.testng.annotations.*;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.lang.reflect.Method;
import java.text.SimpleDateFormat;
import java.util.Date;

/**
 * Created by Automation Team
 */
public class TestInit {
    private static final Logger logToConsole = LoggerFactory.getLogger(TestInit.class);
    protected static ExtentReports extent;
    protected static String suiteName = null, fileName = null;
    protected static ExtentTest pNode;

    @Parameters({"sso"})
    @BeforeSuite(alwaysRun = true)
    public void beforeSuite(ITestContext ctx, @Optional("false") boolean sso) throws Exception {
        /**
         * if the suite is executed from XML then create extent file with Suite Name mentioned in the xml,
         * else
         * use the Class name.
         */
        if (ExtentManager.getFileName() == null) {
            suiteName = (ctx.getSuite().getName().
                    equalsIgnoreCase("Default Suite")) ? getClass().getSimpleName() : ctx.getSuite().getName();
            String timeStamp = new SimpleDateFormat("dd-MM-yyyy_HH-mm").format(new Date());
            ExtentManager.setFileName(suiteName + "_" + timeStamp + ".html");

        }

        // load the automation.properties file
        ConfigInput.init();
        ConfigInput.useSSO = sso;

        // load env data
        DataFactory.loadEnvData();

        // initialize Extent reports
        extent = ExtentManager.getInstanceIC();
        extent.setSystemInfo("Browser", ConfigInput.browser);

        Utils.createDirectoryIfNotPresent(FilePath.dirFailSuitesPath);
        Utils.createDirectoryIfNotPresent(FilePath.dirFileDownloads);
        Utils.createDirectoryIfNotPresent(FilePath.dirDailyExecStatusLog);
        Utils.createDirectoryIfNotPresent(FilePath.dirFailTestRecord);

        pNode = extent.createTest("MASTER SUITE");

    }


    @BeforeClass(alwaysRun = true)
    public void beforeClassRun() throws Exception {

    }


    @BeforeMethod(alwaysRun = true)
    public void beforeMethod(Method method) {

        System.out.print("START TEST: " + method.getName() + "\n");
    }

    @AfterMethod(alwaysRun = true)
    public void afterMethod(ITestResult result, Method method) throws IOException {
        if (result.getStatus() == ITestResult.SUCCESS) {
            logToConsole.info("TEST         >---> " + result.getName() + " - Executed Successfully");
        } else if (result.getStatus() == ITestResult.FAILURE) {
            logToConsole.info("TEST         >---> " + result.getName() + " - Execution Failed");
        } else if (result.getStatus() == ITestResult.SKIP) {
            logToConsole.info("TEST         >---> " + result.getName() + " - Execution Skipped");
            ExtentTest test = pNode.createNode(result.getName() + ": Test Case Execution Skipped!");
            test.skip("Test Case Skipped");
        } else {
            ExtentTest test = pNode.createNode(result.getName() + ": Add Test Case Execution Type in TestInit class");
            test.skip("Test Case type");
        }

        logToConsole.info("END TEST     >---> " + result.getName());
        logToConsole.info("---/");
        extent.flush();
    }

    protected void markSetupAsFailure(Exception e) {
        pNode.fail("Exception: " + e.toString());
        Assert.fail(e.getMessage());
    }

    public static void markTestAsFailure(Exception e, ExtentTest t1) {
        e.printStackTrace();
        t1.fail("Test Case Failed due to Exception");
        t1.error(e);
        Assert.fail(e.getMessage());
    }

    private void updateFailExecutionLog(String objectId, String action, String objectName) throws IOException {
        /**
         * Update daily log as well as the latest log
         * add timestamp to all entry
         */
        String tDate = java.time.LocalDate.now().toString();
        String tStamp = java.time.LocalTime.now().toString();

        File logFile = new File(FilePath.dirDailyExecStatusLog + tDate + ".csv");
        if (!logFile.exists()) {
            try {
                logFile.createNewFile();
            } catch (IOException e) {
                e.printStackTrace();
            }
        }

        File logFile1 = new File(FilePath.fileCurrentExecutionLog);
        if (!logFile1.exists()) {
            try {
                logFile1.createNewFile();
            } catch (IOException e) {
                e.printStackTrace();
            }
        }

        BufferedWriter out = new BufferedWriter(new FileWriter(logFile, true));
        out.newLine();
        out.write(tStamp + "," +
                objectId + "," +
                objectName + "," +
                action);
        out.close();

        BufferedWriter out1 = new BufferedWriter(new FileWriter(FilePath.fileCurrentExecutionLog, true));
        out1.newLine();
        out1.write(tStamp + "," +
                objectId + "," +
                objectName + "," +
                action);
        out1.close();
    }
}

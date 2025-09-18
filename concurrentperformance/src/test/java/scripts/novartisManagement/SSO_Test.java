package scripts.novartisManagement;

import framework.dataEntity.User;
import framework.utility.common.Utils;
import framework.utility.globalConst.FilePath;
import framework.utility.globalVars.GlobalData;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import scripts.TestInit;

import java.io.IOException;

import static scripts.novartisManagement.Ten_ConcurrentSession_Test.averageThePageLoadTime;

public class SSO_Test extends TestInit {

    @BeforeClass(alwaysRun = true)
    public void run() {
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
            Ten_ConcurrentSession_Test.performanceExportReport(1, user.userName, user.passWord, 0);
        }

    }

    @Test(priority = 2)
    public void thread2() throws Exception {
        User user = GlobalData.userList.get(1);
        if (!user.userName.equalsIgnoreCase("")) {
            Ten_ConcurrentSession_Test.performanceExportReport(2, user.userName, user.passWord, 200);
        }
    }

    @Test(priority = 3)
    public void thread3() throws Exception {
        User user = GlobalData.userList.get(2);
        if (!user.userName.equalsIgnoreCase("")) {
            Ten_ConcurrentSession_Test.performanceExportReport(3, user.userName, user.passWord, 400);
        }
    }

    @Test(priority = 4)
    public void thread4() throws Exception {
        User user = GlobalData.userList.get(3);
        if (!user.userName.equalsIgnoreCase("")) {
            Ten_ConcurrentSession_Test.performanceExportReport(4, user.userName, user.passWord, 600);
        }
    }

    @Test(priority = 5)
    public void thread5() throws Exception {
        User user = GlobalData.userList.get(4);
        if (!user.userName.equalsIgnoreCase("")) {
            Ten_ConcurrentSession_Test.performanceExportReport(5, user.userName, user.passWord, 1000);
        }
    }

    @Test(priority = 6)
    public void thread6() throws Exception {
        User user = GlobalData.userList.get(5);
        if (!user.userName.equalsIgnoreCase("")) {
            Ten_ConcurrentSession_Test.performanceExportReport(6, user.userName, user.passWord, 700);
        }
    }

    @Test(priority = 7)
    public void thread7() throws Exception {
        User user = GlobalData.userList.get(6);
        if (!user.userName.equalsIgnoreCase("")) {
            Ten_ConcurrentSession_Test.performanceExportReport(7, user.userName, user.passWord, 900);
        }
    }

    @Test(priority = 8)
    public void thread8() throws Exception {
        User user = GlobalData.userList.get(7);
        if (!user.userName.equalsIgnoreCase("")) {
            Ten_ConcurrentSession_Test.performanceExportReport(8, user.userName, user.passWord, 1200);
        }
    }

    @Test(priority = 9)
    public void thread9() throws Exception {
        User user = GlobalData.userList.get(8);
        if (!user.userName.equalsIgnoreCase("")) {
            Ten_ConcurrentSession_Test.performanceExportReport(9, user.userName, user.passWord, 1400);
        }
    }

    @Test(priority = 10)
    public void thread10() throws Exception {
        User user = GlobalData.userList.get(9);
        if (!user.userName.equalsIgnoreCase("")) {
            Ten_ConcurrentSession_Test.performanceExportReport(10, user.userName, user.passWord, 1600);
        }
    }

}

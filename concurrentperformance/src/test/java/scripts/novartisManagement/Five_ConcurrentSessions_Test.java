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

public class Five_ConcurrentSessions_Test extends TestInit {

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
            Ten_ConcurrentSession_Test.performanceExportReport(1, user.userName, user.passWord, 100000);
        }

    }

    @Test(priority = 2, groups = {"SET_1"})
    public void thread2() throws Exception {
        Thread.sleep(20000);
        User user = GlobalData.userList.get(1);
        if (!user.userName.equalsIgnoreCase("")) {
            Ten_ConcurrentSession_Test.performanceExportReport(2, user.userName, user.passWord, 80000);
        }
    }

    @Test(priority = 3)
    public void thread3() throws Exception {
        Thread.sleep(40000);
        User user = GlobalData.userList.get(2);
        if (!user.userName.equalsIgnoreCase("")) {
            Ten_ConcurrentSession_Test.performanceExportReport(3, user.userName, user.passWord, 60000);
        }
    }

    @Test(priority = 4)
    public void thread4() throws Exception {
        Thread.sleep(60000);
        User user = GlobalData.userList.get(3);
        if (!user.userName.equalsIgnoreCase("")) {
            Ten_ConcurrentSession_Test.performanceExportReport(4, user.userName, user.passWord, 40000);
        }
    }

    @Test(priority = 5)
    public void thread5() throws Exception {
        Thread.sleep(80000);
        User user = GlobalData.userList.get(4);
        if (!user.userName.equalsIgnoreCase("")) {
            Ten_ConcurrentSession_Test.performanceExportReport(5, user.userName, user.passWord, 20000);
        }
    }

}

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

public class Solo_Session_Test extends TestInit {

    @BeforeClass(alwaysRun = true)
    public void run() {
        Utils.clearCsv(FilePath.fileAppLoadTime);
    }

    @AfterClass(alwaysRun = true)
    public void endTest() throws IOException {
        averageThePageLoadTime();
    }

    @Test(priority = 0, enabled = true) // default this should be false
    public void thread0() throws Exception { // only for debug and dev | not for regular execution
        User user = GlobalData.userList.get(0);
        Ten_ConcurrentSession_Test.performanceExportReport(1, user.userName, user.passWord, 0);
    }

}

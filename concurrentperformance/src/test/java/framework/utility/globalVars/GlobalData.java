package framework.utility.globalVars;

import framework.dataEntity.ICDriverData;
import framework.dataEntity.User;

import java.util.ArrayList;
import java.util.List;

public class GlobalData {

    // I C   R e l a t e d   G l o b a l   D a t a
    public static List<ICDriverData> icProcessLookUp;
    public static String reportDir;
    public static String screenshotDir;
    public static String screenshotPath;
    public static List<User> userList = new ArrayList<>();

    public static boolean continueICExecution = true;

}

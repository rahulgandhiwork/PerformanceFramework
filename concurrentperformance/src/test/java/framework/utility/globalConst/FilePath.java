package framework.utility.globalConst;

import java.io.File;

public class FilePath {
    public final static String basePath = new File("").getAbsolutePath();

    // directory
    public final static String dirNovartisTestData = basePath + "/src/test/resources/NovartisTestData/";
    public final static String dirFileDownloads = basePath + "\\downloads";
    public final static String dirReports = basePath + "\\reports\\";

    // Status log files
    public final static String dirFailSuitesPath = basePath + "/src/test/resources/Suites/_02_Fail/";
    public final static String dirFailTestRecord = basePath + "/src/test/resources/FailTestRecords/";
    public final static String dirDailyExecStatusLog = dirFailTestRecord + "DailyLog/";
    public final static String fileCurrentExecutionLog = basePath + "/src/test/resources/FailTestRecords/CCLog.csv";
    public final static String fileAppLoadTime = basePath + "/src/test/resources/AppLoadTime.csv";

    // files
    public final static String fileEnvData = dirNovartisTestData + "EnvData.xlsx";
    public final static String fileSimpleReport = dirReports + "suiteRunReport\\LastRunReport.xlsx";

}

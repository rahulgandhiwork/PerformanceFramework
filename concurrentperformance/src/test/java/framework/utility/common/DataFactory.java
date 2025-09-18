package framework.utility.common;

import framework.dataEntity.ICDriverData;
import framework.dataEntity.User;
import framework.utility.globalConst.ConfigInput;
import framework.utility.globalConst.FilePath;
import framework.utility.globalVars.GlobalData;

import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Random;

public class DataFactory {


    static Object[][] iEnvData =null , appData = null;
    public static void loadEnvData() {
        try {
            // load url and users
            if(ConfigInput.envName.equalsIgnoreCase("xiidra")) {
                iEnvData = ExcelUtils.getTableArray(FilePath.fileEnvData, 0);
                appData = ExcelUtils.getTableArray(FilePath.fileEnvData, 1);
                xiidraComponents();
            }

            if(ConfigInput.envName.equalsIgnoreCase("nuero")) {
                iEnvData = ExcelUtils.getTableArray(FilePath.fileEnvData, 2);
                appData = ExcelUtils.getTableArray(FilePath.fileEnvData, 3);
                nueroComponents();
            }
            ConfigInput.appURL = iEnvData[0][1].toString();
            ConfigInput.proceedUnSafely = iEnvData[1][1].toString().equalsIgnoreCase("true") ? true : false;

            for (int i = 2; i < iEnvData.length; i++) {
                String userName = iEnvData[i][1].toString();
                String passWord = iEnvData[i][2].toString();
                User newUser = new User(userName, passWord);
                GlobalData.userList.add(newUser);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void xiidraComponents(){
        // load thresholds
        ConfigInput.executiveSummaryThresholdAccessor = appData[0][1].toString();
        ConfigInput.executiveSummaryThreshold = appData[1][1].toString();
        ConfigInput.demandAdoptionThresholdAccessor = appData[2][1].toString();
        ConfigInput.demandAdoptionThreshold = appData[3][1].toString();
        ConfigInput.fieldInsightThresholdAccessor = appData[4][1].toString();
        ConfigInput.fieldInsightThreshold = appData[5][1].toString();
        ConfigInput.marketAccessThresholdAccessor = appData[6][1].toString();
        ConfigInput.marketAccessThreshold = appData[7][1].toString();
    }

    public static void nueroComponents(){
        // load thresholds
        ConfigInput.executiveSummaryThresholdAccessor = appData[0][1].toString();
        ConfigInput.executiveSummaryThreshold = appData[1][1].toString();
        ConfigInput.demandPerformanceThresholdAccessor = appData[2][1].toString();
        ConfigInput.demandPerformanceThreshold = appData[3][1].toString();
        ConfigInput.marketAccessThresholdAccessor = appData[4][1].toString();
        ConfigInput.marketAccessThreshold = appData[5][1].toString();
        ConfigInput.fieldInsightThresholdAccessor = appData[6][1].toString();
        ConfigInput.fieldInsightThreshold = appData[7][1].toString();
        ConfigInput.adoptionThresholdAccessor = appData[8][1].toString();
        ConfigInput.adoptionThreshold = appData[9][1].toString();
    }

    /**
     * Load Process Lookup | Map
     *
     * @throws IOException
     */
    public static void loadProcessLookUp() throws IOException {
        try {
            Object[][] iCData = ExcelUtils.getTableArray(FilePath.fileEnvData, 0);
            List<ICDriverData> listIcDriverData = new ArrayList<>();
            // create XML
            for (int i = 0; i < iCData.length; i++) {
                String fileName = "", timePeriod = "", frequency = "", version = "";
                Boolean skipOnFailure = false, isExecute = false;

                isExecute = (iCData[i][11].toString().equalsIgnoreCase("yes")) ? true : false;

                if (!isExecute)
                    continue;

                int sequence = Integer.parseInt(iCData[i][0].toString());
                String module = iCData[i][1].toString();
                String object = iCData[i][2].toString();
                String objectId = iCData[i][3].toString();
                String action = iCData[i][4].toString();

                if (iCData[i][5] != null && !iCData[i][5].toString().equalsIgnoreCase(""))
                    fileName = iCData[i][5].toString();

                if (iCData[i][6] != null && !iCData[i][6].toString().equalsIgnoreCase(""))
                    timePeriod = iCData[i][6].toString();
                else {
                    int processLag = Integer.parseInt(iCData[i][7].toString());
                    timePeriod = DateAndTime.getDateMMddyyyy(-processLag);
                }

                if (iCData[i][7] != null && !iCData[i][8].toString().equalsIgnoreCase(""))
                    frequency = iCData[i][8].toString();

                if (iCData[i][9] != null && !iCData[i][9].toString().equalsIgnoreCase(""))
                    version = iCData[i][9].toString();

                skipOnFailure = (iCData[i][10].toString().equalsIgnoreCase("yes")) ? true : false;

                String timeSlot = iCData[i][12].toString();
                String executeOn = iCData[i][13].toString();

                ICDriverData oData = new ICDriverData(sequence, module, object, objectId, action, fileName, timePeriod,
                        frequency, version, skipOnFailure, isExecute, timeSlot, executeOn);
                listIcDriverData.add(oData);
            }
            GlobalData.icProcessLookUp = listIcDriverData;
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static List<String> getAllExecutionTimeSlots() {
        List<String> tempList = new ArrayList<>();
        for (ICDriverData data : GlobalData.icProcessLookUp) {
            if (!tempList.contains(data.timeSlot)) {
                tempList.add(data.timeSlot);
            }
        }
        return tempList;
    }

    public static String getRandomNumberAsString(int length) {
        return "" + getRandomNumber(length);
    }

    /**
     * Generate Random Number
     *
     * @param length
     * @return
     */
    public static int getRandomNumber(int length) {
        Random r = new Random(System.currentTimeMillis());
        switch (length) {
            case 1: {
                return r.nextInt(99 - 10 + 2) + 10;
            }
            case 3: {
                return r.nextInt(999 - 100 + 1) + 100;
            }
            case 4: {
                return r.nextInt(9999 - 1000 + 1) + 1000;
            }
            case 5: {
                return r.nextInt(99999 - 10000 + 1) + 10000;
            }
            case 6: {
                return r.nextInt(999999 - 100000 + 1) + 100000;
            }
            case 7: {
                return r.nextInt(9999999 - 1000000 + 1) + 1000000;
            }
            case 8: {
                return r.nextInt(99999999 - 10000000 + 1) + 10000000;
            }
            case 9: {
                return r.nextInt(999999999 - 100000000 + 1) + 100000000;
            }
        }
        return length;
    }

    public static String getRandomString(int length) {
        char[] chars = "abcdefghijklmnopqrstuvwxyzhahaha".toCharArray();
        StringBuilder sb = new StringBuilder();
        Random random = new Random();
        for (int i = 0; i < length; i++) {
            char c = chars[random.nextInt(chars.length)];
            sb.append(c);
        }
        return sb.toString();
    }

    /**
     * Get Time Stamp
     *
     * @return
     */
    public static String getTimeStamp() {
        return new SimpleDateFormat("yyyyMMddHHmmss").format(new Date());
    }


}

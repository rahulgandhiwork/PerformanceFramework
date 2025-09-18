package framework.utility.globalConst;

import framework.utility.propertiesManager.AutProperties;
import org.apache.commons.lang3.ObjectUtils;
import org.junit.Assert;

public class ConfigInput {
    public static String browser,
            language,
            country,
            performanceURL,
            geoURL,
            loginId,
            loginPassword,
            appURL,
            demandAdoptionThresholdAccessor,
            demandAdoptionThreshold,
            executiveSummaryThresholdAccessor,
            demandPerformanceThresholdAccessor,
            marketAccessThresholdAccessor,
            fieldInsightThresholdAccessor,
            adoptionThresholdAccessor,
            executiveSummaryThreshold,
            demandPerformanceThreshold,
            marketAccessThreshold,
            fieldInsightThreshold,
            adoptionThreshold,
            envName;

    public static int additionalWaitTime;

    public static boolean proceedUnSafely, useSSO;

    /**
     * C O N F I G U R A T I O N   I N P U T
     */
    public static void init() {

        try {
            envName = System.getProperty("env.name");
            AutProperties Me = AutProperties.getICInstance();
            // browser name
            if (envName == null)
            {
                envName = Me.getProperty("env.name");
            }
            browser = AutProperties.getICInstance().getProperty("browser.name");

            // Localization code
            language = Me.getProperty("locale.language");
            country = Me.getProperty("locale.country");

            if (browser.equalsIgnoreCase("ie")) {
                // sync config for Ie
                additionalWaitTime = 1200;
            } else {
                //sync config for Rest of browsers
                additionalWaitTime = 1000;
            }

        } catch (Exception e) {
            e.printStackTrace();
            Assert.fail("Some thing went wrong, check Novartis.properties File");
        }

    }
}

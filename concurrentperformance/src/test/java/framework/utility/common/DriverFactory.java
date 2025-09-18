package framework.utility.common;

import framework.utility.globalConst.FilePath;
import framework.utility.propertiesManager.AutProperties;
import org.openqa.selenium.UnexpectedAlertBehaviour;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxProfile;
import org.openqa.selenium.ie.InternetExplorerDriver;
import org.openqa.selenium.remote.CapabilityType;
import org.openqa.selenium.remote.DesiredCapabilities;

import java.util.HashMap;
import java.util.concurrent.TimeUnit;

public class DriverFactory {

    private static final String CHROME = "chrome";
    private static final String IE = "ie";
    private static final String DEFAULT = "firefox";
    public static WebDriver driver;

    public static WebDriver getDriver() {
        if (driver == null) {
            driver = createDriver();
            driver.manage().timeouts().implicitlyWait(15, TimeUnit.SECONDS);
            driver.manage().window().maximize();
        }
        return driver;
    }

    public static WebDriver createDriver() {
        String browser = AutProperties.getICInstance().getProperty("browser.name");
        if (browser.equalsIgnoreCase(CHROME)) {

            /**
             * Chrome
             */
            System.setProperty("webdriver.chrome.driver", "drivers/chromedriver.exe");

            // preferences
            HashMap<String, Object> chromePrefs = new HashMap<>();
            chromePrefs.put("download.default_directory", FilePath.dirFileDownloads);
            chromePrefs.put(CapabilityType.UNEXPECTED_ALERT_BEHAVIOUR, org.openqa.selenium.UnexpectedAlertBehaviour.ACCEPT);
            chromePrefs.put("profile.default_content_settings.popups", 0);
            chromePrefs.put("profile.default_content_setting_values.notifications", 2);

            // options
            ChromeOptions options = new ChromeOptions();
            options.setExperimentalOption("prefs", chromePrefs);
            options.setCapability(CapabilityType.UNEXPECTED_ALERT_BEHAVIOUR, UnexpectedAlertBehaviour.IGNORE);
            options.setCapability(CapabilityType.ACCEPT_SSL_CERTS, true);
            options.setCapability(CapabilityType.ForSeleniumServer.ENSURING_CLEAN_SESSION, true);
            options.setCapability(ChromeOptions.CAPABILITY, options);

            options.addArguments("--disable-dev-shm-usage");

            // return driver
            return new ChromeDriver(options);
        } else if (browser.toLowerCase().equals(IE)) {
            /**
             * IE Browser
             */
            System.setProperty("webdriver.edge.driver", "drivers/msedgedriver.exe");

           /* // preferences
            HashMap<String, Object> edgePrefs = new HashMap<String, Object>();
            edgePrefs.put("download.default_directory", FilePath.dirFileDownloads);
            edgePrefs.put(CapabilityType.UNEXPECTED_ALERT_BEHAVIOUR, org.openqa.selenium.UnexpectedAlertBehaviour.ACCEPT);
            edgePrefs.put("profile.default_content_settings.popups", 0);
            edgePrefs.put("profile.default_content_setting_values.notifications", 2);

            // options
            EdgeOptions options = new EdgeOptions();
            options.setCapability("prefs", edgePrefs);
            options.setCapability(CapabilityType.UNEXPECTED_ALERT_BEHAVIOUR, UnexpectedAlertBehaviour.IGNORE);
            options.setCapability(CapabilityType.ACCEPT_SSL_CERTS, true);
            options.setCapability(CapabilityType.ForSeleniumServer.ENSURING_CLEAN_SESSION, true);
            options.setCapability(ChromeOptions.CAPABILITY, options);*/
            return new EdgeDriver();
        } else {
            /**
             * FireFox
             */
            System.setProperty("webdriver.gecko.driver", "drivers/geckodriver.exe");

            FirefoxProfile profile = new FirefoxProfile();
            profile.setAcceptUntrustedCertificates(false);
            profile.setAssumeUntrustedCertificateIssuer(true);
            profile.setPreference("browser.download.folderList", 2);
            profile.setPreference("browser.helperApps.alwaysAsk.force", false);
            profile.setPreference("browser.download.manager.showWhenStarting", false);
            profile.setPreference("dom.file.createInChild", true);
            profile.setPreference("browser.download.downloadDir", FilePath.dirFileDownloads);

            DesiredCapabilities dc = DesiredCapabilities.firefox();
            dc.setCapability(FirefoxDriver.PROFILE, profile);
            dc.setCapability("marionette", true);

            return new FirefoxDriver(dc);
        }

        //return null;
    }


    public static void closeDriver() {
        driver.close();
    }

    public static void quitDriver() {
        if (driver == null) {
            return;
        }
        driver.quit();
        driver = null;

    }

}

package framework.utility.propertiesManager;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

public final class AutProperties {

    private static final String PROPERTIES_FILE = "/automation.properties";
    private static final String IC_PROPERTIES_FILE = "/Novartis.properties";
    private static Properties properties = new Properties();

    /**
     * static method to get Instance of class AutProperties
     *
     * @return
     */
    public static AutProperties getInstance() {
        final AutProperties me = new AutProperties();
        me.loadProperties(me.getPropertiesFile(PROPERTIES_FILE));
        return me;
    }

    public static AutProperties getICInstance() {
        final AutProperties me = new AutProperties();
        me.loadProperties(me.getPropertiesFile(IC_PROPERTIES_FILE));
        return me;
    }

    /**
     * Step 1
     * Get the Property file as input stream
     *
     * @return
     */
    private InputStream getPropertiesFile(String fileName) {
        return this.getClass().getResourceAsStream(fileName);
    }

    /**
     * Step 2
     * Load Properties
     *
     * @param propertiesStream
     */
    private void loadProperties(InputStream propertiesStream) {
        try {
            properties.load(propertiesStream);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public String getProperty(String key) {
        return properties.getProperty(key);
    }

    public String getProperty(String key, String defaultValue) {
        return properties.getProperty(key, defaultValue);
    }

    public void setProperty(String key, String value) {
        properties.setProperty(key, value);
    }

}

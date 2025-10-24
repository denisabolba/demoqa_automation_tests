package dataProvider;

import enums.DriverType;
import enums.EnvironmentType;

import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.util.Properties;

public class ConfigFileReader {

    private Properties properties;
    private final String propertyFilePath = "configs/Configuration.properties";


    public ConfigFileReader(){
        BufferedReader reader;
        try {
            reader = new BufferedReader(new FileReader(propertyFilePath));
            properties = new Properties();
            try {
                properties.load(reader);
                reader.close();
            } catch (IOException e) {
                e.printStackTrace();
            }
        } catch (FileNotFoundException e) {
            e.printStackTrace();
            throw new RuntimeException("Configuration.properties not found at " + propertyFilePath);
        }
    }

    public String getDriverPath(){
        String driverPath = properties.getProperty("driverPath");
        if(driverPath!= null) return driverPath;
        else throw new RuntimeException("driverPath not specified in the Configuration.properties file.");
    }

    public long getImplicitlyWait() {
        String implicitlyWait = properties.getProperty("implicitlyWait");
        if(implicitlyWait != null) {
            try{
                return Long.parseLong(implicitlyWait);
            }catch(NumberFormatException e) {
                throw new RuntimeException("Not able to parse value : " + implicitlyWait + " in to Long");
            }
        }
        return 30;
    }

    public String getHomePageUrl() {
        String homePageUrl = properties.getProperty("homePageUrl");
        if (homePageUrl != null) return homePageUrl;
        else throw new RuntimeException("homePageUrl not specified in the Configuration.properties file.");
    }

    public String getButtonsPageUrl() {
        String buttonsPageUrl = properties.getProperty("buttonsPageUrl");
        if (buttonsPageUrl != null) return buttonsPageUrl;
        else throw new RuntimeException("buttonsPageUrl not specified in the Configuration.properties file.");
    }

    public String getDropdownPageUrl() {
        String dropdownPageUrl = properties.getProperty("dropdownPageUrl");
        if (dropdownPageUrl != null) return dropdownPageUrl;
        else throw new RuntimeException("dropdownPageUrl not specified in the Configuration.properties file.");
    }

    public String getUploadPageUrl() {
        String uploadPageUrl = properties.getProperty("uploadPageUrl");
        if (uploadPageUrl != null) return uploadPageUrl;
        else throw new RuntimeException("uploadPageUrl not specified in the Configuration.properties file.");
    }

    public String getDatePickerPageUrl() {
        String datePickerPageUrl = properties.getProperty("datePickerPageUrl");
        if (datePickerPageUrl != null) return datePickerPageUrl;
        else throw new RuntimeException("datePickerPageUrl not specified in the Configuration.properties file.");
    }

    public DriverType getBrowser() {
        String browserName = properties.getProperty("browser");
        if(browserName == null || browserName.equals("chrome")) return DriverType.CHROME;
        else if(browserName.equalsIgnoreCase("firefox")) return DriverType.FIREFOX;
        else if(browserName.equals("iexplorer")) return DriverType.INTERNETEXPLORER;
        else throw new RuntimeException("Browser Name Key value in Configuration.properties is not matched : " + browserName);
    }

    public EnvironmentType getEnvironment() {
        String environmentName = properties.getProperty("environment");
        if(environmentName == null || environmentName.equalsIgnoreCase("local")) return EnvironmentType.LOCAL;
        else if(environmentName.equals("remote")) return EnvironmentType.REMOTE;
        else throw new RuntimeException("Environment Type Key value in Configuration.properties is not matched : " + environmentName);
    }

    public Boolean getBrowserWindowSize() {
        String windowSize = properties.getProperty("windowMaximize");
        if(windowSize != null) return Boolean.valueOf(windowSize);
        return true;
    }
}
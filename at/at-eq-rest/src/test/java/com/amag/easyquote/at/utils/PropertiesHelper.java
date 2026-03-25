package com.amag.easyquote.at.utils;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.FileReader;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Properties;

/**
 * Utility class to operate with properties
 *
 * @author Evgeniy Hraichonak
 * @date   08/03/2018
 */
public class PropertiesHelper {

    public static String BASE_URL_PROP_NAME="baseURL";
    public static String BASE_API_URL_PROP_NAME="baseAPIURL";
    public static String BASE_STORAGE_URL_PROP_NAME="storageURL";
    public static String DEFAULT_USER_PROP_NAME="defaultUser";
    public static String DEFAULT_USER_TEMPLATE_PROP_NAME="defaultUserTemplate";
    public static String DEFAULT_PASSWORD_PROP_NAME="defaultUserPassword";

    static final Logger logger = LoggerFactory.getLogger(PropertiesHelper.class);

    static final String mainPropFile = "config.properties";
    static private HashMap<String, String> propsMap = new HashMap();

    /**
     * Initialize properties map
     *
     * @return - HashMap - result hash map
     */
    static HashMap<String, String> initProperties() {
        Properties properties = new Properties();
        try {
            properties.load(new FileReader(PropertiesHelper.class.getClassLoader().getResource(mainPropFile).getPath()));
        } catch (Exception e) {
            throw new RuntimeException("Error occurred during the attempt to read properties", e);
        }
        for (String key : properties.stringPropertyNames()) {
            String value = properties.getProperty(key);
            Object propVal = System.getProperty(key);
            propsMap.put(key, (propVal == null) ? value : propVal.toString());
        }
        logger.info(Arrays.toString(propsMap.entrySet().toArray()));
        return propsMap;
    }

    /**
     * Get property value
     *
     * @param propName - String - property name
     * @return String - target property value
     */
    public static String getPropValue(String propName) {
        if (propsMap.isEmpty()) {
            initProperties();
        }
        return propsMap.get(propName);
    }
    public static String getPropValueWithPlaceholder(String propName, String ... placeholders) {
        if (propsMap.isEmpty()) {
            initProperties();
        }
        return String.format(propsMap.get(propName),placeholders);
    }
    public static Integer getIntPropValue(String propName) {
         return Integer.parseInt(getPropValue(propName));
    }

    public static Boolean getBoolPropValue(String propName) {
        return Boolean.parseBoolean(getPropValue(propName));
    }

    public static String getPropValue(String propName,String defaultValue) {

        return (getPropValue(propName)==null)?defaultValue:getPropValue(propName);
    }
}

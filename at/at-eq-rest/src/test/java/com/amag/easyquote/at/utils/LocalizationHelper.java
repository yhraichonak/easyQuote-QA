package com.amag.easyquote.at.utils;

import org.hamcrest.MatcherAssert;
import org.hamcrest.Matchers;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.FileReader;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Properties;

/**
 * Utility class to operate with localization
 *
 * @author Evgeniy Hraichonak
 * @date   24/03/2024
 */
public class LocalizationHelper {


    static final Logger logger = LoggerFactory.getLogger(LocalizationHelper.class);

    static final String LOCALIZATION_FILE_TEMPLATE = "loc/%s.json";
    static final String LOCALIZATION_EXTRA_FILE_TEMPLATE = "loc/%s_extra.json";
    static public HashMap localization = new HashMap();

    static void initLocalization() {
        String localizationFile=String.format(LOCALIZATION_FILE_TEMPLATE, PropertiesHelper.getPropValue("language"));
        String localizationFileExtra=String.format(LOCALIZATION_EXTRA_FILE_TEMPLATE, PropertiesHelper.getPropValue("language"));
        localization=JSONHelper.parseJsonStringToMap(FileHelper.getResourceFileContent(localizationFile));
        localization.putAll(JSONHelper.parseJsonStringToMap(FileHelper.getResourceFileContent(localizationFileExtra)));
    }
    public static String getLocValue(String propName) {
        if (localization.isEmpty()) {
            initLocalization();
        }
        String [] lovPath=propName.split("\\.");

        if (localization.get(lovPath[0])==null) throw new AssertionError("Unknown localization value requested ["+lovPath[0]+"] in ["+
                PropertiesHelper.getPropValue("language")+"] locale");
        Object result=localization.get(lovPath[0]);
        for (int i=1; i<lovPath.length; i++){
            try {
                result = ((HashMap) result).get(lovPath[i]);
                MatcherAssert.assertThat(result, Matchers.notNullValue());
            }catch (Throwable t){
                throw new AssertionError("Unknown localization value requested ["+lovPath[i]+"] from ["+propName+"] in ["+
                        PropertiesHelper.getPropValue("language")+"] locale");
            }
        }
        return result.toString();
    }
    public static String tryGetLocValue(String propName) {
       try{
           return getLocValue(propName);
       }catch (Throwable t){
           return "UNDEFINED";
       }
    }
}

package com.amag.easyquote.at.utils;

import com.fasterxml.jackson.core.JsonParser;
import com.fasterxml.jackson.databind.DeserializationFeature;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.amag.easyquote.at.api.steps.BaseSteps;
import io.cucumber.java.hu.Ha;

import java.io.File;
import java.io.IOException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.stream.Collectors;

/**
 * Utility class to work with json files
 *
 * @author Evgeniy Hraichonak
 * @date 08/17/2018
 */
public class JSONHelper {
    public static HashMap<String, String> parseJsonStringToMap(String sourceJson) {
        HashMap<String, String> parsedAttrMap=new HashMap<>();
        if (sourceJson!=null) {
            try {
                sourceJson = new String(sourceJson.getBytes(),StandardCharsets.UTF_8);
                ObjectMapper objectMapper = new ObjectMapper();
                objectMapper.configure(DeserializationFeature.FAIL_ON_UNKNOWN_PROPERTIES, false);
                objectMapper.configure(JsonParser.Feature.ALLOW_UNQUOTED_CONTROL_CHARS, true);

                parsedAttrMap = objectMapper.readValue(escapeJsonSymbols(BaseSteps.processParameter(sourceJson)),
                                                   HashMap.class);
            } catch (IOException ex) {
                throw new RuntimeException("Error occurred during the attempt to parse " + sourceJson + " into JSON mapping values", ex);
            }
        }
        return parsedAttrMap;
    }

    public static HashMap<String, HashMap<String,String>> parseJsonStringToMapOfMaps(String sourceJson) {
        HashMap<String, HashMap<String,String>> parsedAttrMap=new HashMap<>();
        if (sourceJson!=null) {
            try {
                parsedAttrMap = new ObjectMapper().readValue(escapeJsonSymbols(BaseSteps.processParameter(sourceJson)),
                        HashMap.class);
            } catch (IOException ex) {
                throw new RuntimeException("Error occurred during the attempt to parse " + sourceJson + " into JSON mapping values", ex);
            }
        }
        return parsedAttrMap;
    }

    public static HashMap readJsonFile(File inputJSON) {
        HashMap result = null;
        try {
            String inputJSONString = Files.readAllLines(inputJSON.toPath()).stream().collect(Collectors.joining(""));
            result = new ObjectMapper().readValue(escapeJsonSymbols(inputJSONString), HashMap.class);
        } catch (Throwable t) {
            throw new RuntimeException("Unable to parse json file", t);
        }
        return result;
    }

    public static ArrayList parseJsonStringToList(String sourceJson) {
        ArrayList parsedObjects=new ArrayList();
        if (sourceJson!=null) {
            try {
                parsedObjects = new ObjectMapper().readValue( escapeJsonSymbols(BaseSteps.processParameter(sourceJson)),
                        ArrayList.class);
            } catch (IOException ex) {
                throw new RuntimeException("Error occurred during the attempt to parse " + sourceJson + " into JSON list values", ex);
            }
        }
        return parsedObjects;
    }

    public static String escapeJsonSymbols(String sourceJSONString){
        return sourceJSONString.replace("\\","\\\\");
    }
    
    public static HashMap<String, String> buildItemMap( String p_itemDetails, boolean p_allowEmptyValues ) {
      if( p_itemDetails.isEmpty() ) {
        return null;
      }
      HashMap<String, String> l_itemMap = parseJsonStringToMap( BaseSteps.processParameter( p_itemDetails ) );
      if( !p_allowEmptyValues ) {
        l_itemMap.entrySet().removeIf( i -> i.getValue() instanceof String && i.getValue().isEmpty() );
      }
      return l_itemMap;
    }
    
}

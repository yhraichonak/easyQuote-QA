package com.amag.easyquote.at.utils;

import org.apache.commons.lang3.RandomStringUtils;

import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class StringHelper {
    public static String extractFirstURL(String sourceString) {
        List<String> containedUrls = new ArrayList<>();
        String urlRegex = "((https?|ftp|gopher|telnet|file):((//)|(\\\\))+[\\w\\d:#@%/;$()~_?\\+-=\\\\\\.&]*)";
        Pattern pattern = Pattern.compile(urlRegex, Pattern.CASE_INSENSITIVE);
        Matcher urlMatcher = pattern.matcher(sourceString);

        while (urlMatcher.find())
        {
            containedUrls.add(sourceString.substring(urlMatcher.start(0),
                    urlMatcher.end(0)));
        }
        return containedUrls.get(0);
    }
    public static String getRandomString(String prefix, int size) {
        return prefix+""+ RandomStringUtils.randomAlphabetic(size);
    }
    public static String extractSubstringByRegexp(String sourceString,String regexp) {
        Pattern ptrn=Pattern.compile(regexp);
        Matcher matcher=ptrn.matcher(sourceString);
        return matcher.find()?matcher.group(0):null;
    }
}

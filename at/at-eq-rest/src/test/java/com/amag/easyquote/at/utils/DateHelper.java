package com.amag.easyquote.at.utils;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.concurrent.TimeUnit;

public class DateHelper {

    public static long getDateDiff(Date date1, Date date2, TimeUnit timeUnit) {
        long diffInMillies = date2.getTime() - date1.getTime();
        return timeUnit.convert(diffInMillies, timeUnit);
    }

    public static String reformatDate(String sourceString, String sourceFormat, String targetFormat) {
        {
            String result;
            SimpleDateFormat parser = new SimpleDateFormat(sourceFormat);
            try {
                result = new SimpleDateFormat(targetFormat).format(parser.parse(sourceString));
            } catch (Throwable t) {
                throw new AssertionError("Unable to reformat date [" + sourceString + "] from format [" + sourceFormat + "] to [" + targetFormat + "]");
            }
            return result;
        }
    }
}

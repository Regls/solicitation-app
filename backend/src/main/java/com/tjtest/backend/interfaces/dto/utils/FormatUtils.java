package com.tjtest.backend.interfaces.dto.utils;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class FormatUtils {
    
     private static final DateTimeFormatter DEFAULT_DATE_TIME_FORMAT = 
        DateTimeFormatter.ofPattern("MM/dd/yyyy HH:mm");

    private FormatUtils() {
    }

    public static String formatDateTime(LocalDateTime dateTime) {
        if (dateTime == null){
            return null;
        }
        return dateTime.format(DEFAULT_DATE_TIME_FORMAT);
    }
}

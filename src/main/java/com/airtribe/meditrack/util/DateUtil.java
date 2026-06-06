package com.airtribe.meditrack.util;

import java.time.LocalDate;

public class DateUtil {

    public static LocalDate
    convertToDate(String date){

        return LocalDate.parse(date);
    }
}

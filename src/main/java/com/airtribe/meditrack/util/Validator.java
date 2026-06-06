package com.airtribe.meditrack.util;

public class Validator {

    public static boolean isValidPhone(String phone) {
        return phone != null && phone.matches("\\d{10}");
    }

    public static boolean isNotBlank(String value) {
        return value != null && !value.isBlank();
    }

    public static boolean isPositive(int number) {
        return number > 0;
    }
}

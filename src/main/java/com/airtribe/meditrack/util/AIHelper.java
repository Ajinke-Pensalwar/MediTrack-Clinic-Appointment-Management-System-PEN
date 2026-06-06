package com.airtribe.meditrack.util;

public class AIHelper {

    public static String
    recommendDoctor(
            String symptom){

        if(symptom.contains("heart"))
            return "CARDIOLOGIST";

        return "GENERAL";
    }
}

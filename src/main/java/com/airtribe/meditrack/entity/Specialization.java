package com.airtribe.meditrack.entity;

public enum Specialization {
    GENERAL_PRACTITIONER("General Practitioner"),
    CARDIOLOGIST("Cardiologist"),
    DERMATOLOGIST("Dermatologist"),
    PEDIATRICIAN("Pediatrician"),
    ORTHOPEDIC("Orthopedic");

    private final String displayName;

    Specialization(String displayName) {
        this.displayName = displayName;
    }

    public String displayName() {
        return displayName;
    }

    public static Specialization fromOrdinal(int ordinal) {
        Specialization[] values = values();
        if (ordinal < 0 || ordinal >= values.length) {
            return GENERAL_PRACTITIONER;
        }
        return values[ordinal];
    }
}

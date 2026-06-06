package com.airtribe.meditrack.entity;

import com.airtribe.meditrack.exception.InvalidDataException;

public class Patient extends Person implements Cloneable {

    private int age;
    private String disease;

    public Patient(int id, String name, String phone, int age, String disease) throws InvalidDataException {
        super(id, name, phone);
        if (age <= 0) {
            throw new InvalidDataException("Age must be greater than zero.");
        }
        if (disease == null || disease.isBlank()) {
            throw new InvalidDataException("Disease description cannot be empty.");
        }
        this.age = age;
        this.disease = disease;
    }

    public int getAge() {
        return age;
    }

    public String getDisease() {
        return disease;
    }

    @Override
    public Patient clone() {
        try {
            return (Patient) super.clone();
        } catch (CloneNotSupportedException e) {
            throw new AssertionError(e);
        }
    }

    @Override
    public String getDisplay() {
        return String.format("ID=%d, Name='%s', Age=%d, Phone='%s', Disease='%s'", getId(), getName(), age, getPhone(), disease);
    }

    @Override
    public String toString() {
        return getDisplay();
    }
}

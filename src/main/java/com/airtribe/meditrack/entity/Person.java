package com.airtribe.meditrack.entity;

public class Person extends MedicalEntity {

    protected String phone;

    public Person(int id, String name, String phone) {
        super(id, name);
        this.phone = phone;
    }

    public String getPhone() {
        return phone;
    }

    @Override
    public String getDisplay() {
        return String.format("ID=%d, Name='%s', Phone='%s'", getId(), getName(), phone);
    }

    @Override
    public String toString() {
        return getDisplay();
    }
}

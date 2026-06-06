package com.airtribe.meditrack.entity;

import com.airtribe.meditrack.exception.InvalidDataException;

public class Doctor extends Person implements Cloneable {

    private final Specialization specialization;
    private final double consultationFee;

    public Doctor(int id, String name, String phone, Specialization specialization, double consultationFee) throws InvalidDataException {
        super(id, name, phone);
        if (consultationFee < 0) {
            throw new InvalidDataException("Consultation fee cannot be negative.");
        }
        this.specialization = specialization;
        this.consultationFee = consultationFee;
    }

    public Specialization getSpecialization() {
        return specialization;
    }

    public double getConsultationFee() {
        return consultationFee;
    }

    @Override
    public Doctor clone() {
        try {
            return (Doctor) super.clone();
        } catch (CloneNotSupportedException e) {
            throw new AssertionError(e);
        }
    }

    @Override
    public String getDisplay() {
        return String.format("ID=%d, Name='%s', Specialization='%s', Phone='%s', Fee=%.2f", getId(), getName(), specialization.displayName(), getPhone(), consultationFee);
    }

    @Override
    public String toString() {
        return getDisplay();
    }
}

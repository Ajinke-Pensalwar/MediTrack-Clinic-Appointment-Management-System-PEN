package com.airtribe.meditrack.entity;

import com.airtribe.meditrack.interfaces.Payable;

public abstract class Bill implements Payable {

    protected final int billId;
    protected final Patient patient;
    protected final Doctor doctor;
    protected final double baseFee;

    protected Bill(int billId, Patient patient, Doctor doctor, double baseFee) {
        this.billId = billId;
        this.patient = patient;
        this.doctor = doctor;
        this.baseFee = baseFee;
    }

    public int getBillId() {
        return billId;
    }

    public Patient getPatient() {
        return patient;
    }

    public Doctor getDoctor() {
        return doctor;
    }

    public abstract double calculateAmount();

    public BillSummary summary() {
        return new BillSummary(billId, calculateAmount());
    }
}

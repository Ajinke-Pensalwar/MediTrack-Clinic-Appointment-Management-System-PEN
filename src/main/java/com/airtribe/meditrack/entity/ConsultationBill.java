package com.airtribe.meditrack.entity;

import com.airtribe.meditrack.constants.Constants;

public class ConsultationBill extends Bill {

    public ConsultationBill(int billId, Patient patient, Doctor doctor) {
        super(billId, patient, doctor, doctor.getConsultationFee());
    }

    @Override
    public double calculateAmount() {
        return baseFee + (baseFee * Constants.TAX_RATE);
    }
}

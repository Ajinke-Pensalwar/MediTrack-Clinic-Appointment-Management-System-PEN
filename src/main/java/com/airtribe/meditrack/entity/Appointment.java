package com.airtribe.meditrack.entity;

import java.time.LocalDate;

public class Appointment implements Cloneable {

    private final int id;
    private Doctor doctor;
    private Patient patient;
    private LocalDate appointmentDate;
    private AppointmentStatus status;

    public Appointment(int id, Patient patient, Doctor doctor, LocalDate appointmentDate) {
        this.id = id;
        this.patient = patient;
        this.doctor = doctor;
        this.appointmentDate = appointmentDate;
        this.status = AppointmentStatus.PENDING;
    }

    public int getId() {
        return id;
    }

    public Doctor getDoctor() {
        return doctor;
    }

    public Patient getPatient() {
        return patient;
    }

    public LocalDate getAppointmentDate() {
        return appointmentDate;
    }

    public AppointmentStatus getStatus() {
        return status;
    }

    public void setStatus(AppointmentStatus status) {
        this.status = status;
    }

    @Override
    public Appointment clone() {
        try {
            Appointment copy = (Appointment) super.clone();
            copy.patient = patient.clone();
            copy.doctor = doctor.clone();
            return copy;
        } catch (CloneNotSupportedException e) {
            throw new AssertionError(e);
        }
    }

    @Override
    public String toString() {
        return String.format("Appointment ID=%d, Patient=%s, Doctor=%s, Date=%s, Status=%s",
                id,
                patient.getName(),
                doctor.getName(),
                appointmentDate,
                status);
    }
}

package com.airtribe.meditrack.service;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.airtribe.meditrack.entity.Appointment;
import com.airtribe.meditrack.entity.AppointmentStatus;
import com.airtribe.meditrack.entity.Doctor;
import com.airtribe.meditrack.entity.Patient;
import com.airtribe.meditrack.exception.InvalidDataException;

public class AppointmentService {

    private final Map<Integer, Appointment> appointmentsById = new HashMap<>();
    private final List<Appointment> appointments = new ArrayList<>();

    public Appointment createAppointment(int id, Patient patient, Doctor doctor, LocalDate appointmentDate) throws InvalidDataException {
        if (patient == null) {
            throw new InvalidDataException("Patient cannot be null.");
        }
        if (doctor == null) {
            throw new InvalidDataException("Doctor cannot be null.");
        }
        Appointment appointment = new Appointment(id, patient, doctor, appointmentDate);
        appointments.add(appointment);
        appointmentsById.put(appointment.getId(), appointment);
        appointment.setStatus(AppointmentStatus.CONFIRMED);
        return appointment;
    }

    public void cancelAppointment(int id) throws InvalidDataException {
        Appointment appointment = appointmentsById.get(id);
        if (appointment == null) {
            throw new InvalidDataException("Appointment not found.");
        }
        if (appointment.getStatus() == AppointmentStatus.CANCELLED) {
            throw new InvalidDataException("Appointment is already cancelled.");
        }
        appointment.setStatus(AppointmentStatus.CANCELLED);
    }

    public List<Appointment> getAllAppointments() {
        return new ArrayList<>(appointments);
    }

    public Appointment findById(int id) {
        return appointmentsById.get(id);
    }
}

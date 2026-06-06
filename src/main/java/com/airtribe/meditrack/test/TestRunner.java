package com.airtribe.meditrack.test;

import com.airtribe.meditrack.entity.Appointment;
import com.airtribe.meditrack.entity.AppointmentStatus;
import com.airtribe.meditrack.entity.Doctor;
import com.airtribe.meditrack.entity.Patient;
import com.airtribe.meditrack.entity.Specialization;
import com.airtribe.meditrack.exception.InvalidDataException;
import com.airtribe.meditrack.service.AppointmentService;
import com.airtribe.meditrack.service.DoctorService;
import com.airtribe.meditrack.service.PatientService;

import java.time.LocalDate;

public class TestRunner {

    public static void main(String[] args) throws InvalidDataException {
        PatientService patientService = new PatientService();
        DoctorService doctorService = new DoctorService();
        AppointmentService appointmentService = new AppointmentService();

        Patient patient = new Patient(101, "Ajinkya", "9876543210", 25, "Fever");
        Doctor doctor = new Doctor(102, "Dr. Mehta", "9123456780", Specialization.GENERAL_PRACTITIONER, 500.0);

        patientService.addPatient(patient);
        doctorService.addDoctor(doctor);

        Appointment appointment = appointmentService.createAppointment(103, patient, doctor, LocalDate.now());
        System.out.println("Created appointment: " + appointment);

        appointmentService.cancelAppointment(appointment.getId());
        System.out.println("Cancelled appointment status: " + appointment.getStatus());

        System.out.println("All patients:");
        patientService.getAllPatients().forEach(System.out::println);
        System.out.println("All doctors:");
        doctorService.getAllDoctors().forEach(System.out::println);
    }
}

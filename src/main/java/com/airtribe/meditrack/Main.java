package com.airtribe.meditrack;

import com.airtribe.meditrack.entity.Appointment;
import com.airtribe.meditrack.entity.AppointmentStatus;
import com.airtribe.meditrack.entity.Bill;
import com.airtribe.meditrack.entity.BillSummary;
import com.airtribe.meditrack.entity.ConsultationBill;
import com.airtribe.meditrack.entity.Doctor;
import com.airtribe.meditrack.entity.Patient;
import com.airtribe.meditrack.entity.Specialization;
import com.airtribe.meditrack.exception.InvalidDataException;
import com.airtribe.meditrack.service.AppointmentService;
import com.airtribe.meditrack.service.DoctorService;
import com.airtribe.meditrack.service.PatientService;
import com.airtribe.meditrack.util.CSVUtil;
import com.airtribe.meditrack.util.IdGenerator;

import java.io.IOException;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.List;
import java.util.Scanner;

public class Main {

    private static final Scanner SCANNER = new Scanner(System.in);
    private static final DateTimeFormatter DATE_FORMATTER = DateTimeFormatter.ofPattern("yyyy-MM-dd");

    private static final PatientService PATIENT_SERVICE = new PatientService();
    private static final DoctorService DOCTOR_SERVICE = new DoctorService();
    private static final AppointmentService APPOINTMENT_SERVICE = new AppointmentService();

    public static void main(String[] args) {
        if (args.length > 0 && "--loadData".equals(args[0])) {
            loadPersistedData();
        }

        while (true) {
            printMenu();
            int choice = readInt("Enter Choice: ");

            switch (choice) {
                case 1:
                    addPatient();
                    break;
                case 2:
                    viewPatients();
                    break;
                case 3:
                    addDoctor();
                    break;
                case 4:
                    viewDoctors();
                    break;
                case 5:
                    createAppointment();
                    break;
                case 6:
                    viewAppointments();
                    break;
                case 7:
                    cancelAppointment();
                    break;
                case 8:
                    generateBill();
                    break;
                case 9:
                    persistData();
                    System.out.println("Exiting MediTrack. Goodbye!");
                    System.exit(0);
                    break;
                default:
                    System.out.println("Invalid choice. Please select a number from 1 to 9.");
            }

            System.out.println();
        }
    }

    private static void printMenu() {
        System.out.println("1. Add Patient");
        System.out.println("2. View Patients");
        System.out.println("3. Add Doctor");
        System.out.println("4. View Doctors");
        System.out.println("5. Create Appointment");
        System.out.println("6. View Appointments");
        System.out.println("7. Cancel Appointment");
        System.out.println("8. Generate Bill");
        System.out.println("9. Exit");
    }

    private static int readInt(String prompt) {
        System.out.print(prompt);
        while (!SCANNER.hasNextInt()) {
            SCANNER.nextLine();
            System.out.print("Invalid number. " + prompt);
        }
        int value = SCANNER.nextInt();
        SCANNER.nextLine();
        return value;
    }

    private static String readString(String prompt) {
        System.out.print(prompt);
        return SCANNER.nextLine().trim();
    }

    private static void addPatient() {
        try {
            String name = readString("Enter Patient Name: ");
            int age = readInt("Enter Age: ");
            String phone = readString("Enter Phone: ");
            String disease = readString("Enter Disease: ");

            Patient patient = new Patient(IdGenerator.getInstance().generateId(), name, phone, age, disease);
            PATIENT_SERVICE.addPatient(patient);
            System.out.println("Patient Added Successfully.");
        } catch (InvalidDataException e) {
            System.out.println("Unable to add patient: " + e.getMessage());
        }
    }

    private static void viewPatients() {
        List<Patient> patients = PATIENT_SERVICE.getAllPatients();
        if (patients.isEmpty()) {
            System.out.println("No patients found.");
            return;
        }
        System.out.println("Patients:");
        patients.forEach(System.out::println);
    }

    private static void addDoctor() {
        try {
            String name = readString("Enter Doctor Name: ");
            String phone = readString("Enter Phone: ");
            Specialization specialization = chooseSpecialization();
            System.out.print("Enter Consultation Fee: ");
            while (!SCANNER.hasNextDouble()) {
                SCANNER.nextLine();
                System.out.print("Invalid amount. Enter Consultation Fee: ");
            }
            double fee = SCANNER.nextDouble();
            SCANNER.nextLine();

            Doctor doctor = new Doctor(IdGenerator.getInstance().generateId(), name, phone, specialization, fee);
            DOCTOR_SERVICE.addDoctor(doctor);
            System.out.println("Doctor Added Successfully.");
        } catch (InvalidDataException e) {
            System.out.println("Unable to add doctor: " + e.getMessage());
        }
    }

    private static Specialization chooseSpecialization() {
        System.out.println("Select Specialization:");
        for (Specialization spec : Specialization.values()) {
            System.out.println(spec.ordinal() + 1 + ". " + spec.displayName());
        }
        int index = readInt("Enter choice: ");
        return Specialization.fromOrdinal(index - 1);
    }

    private static void viewDoctors() {
        List<Doctor> doctors = DOCTOR_SERVICE.getAllDoctors();
        if (doctors.isEmpty()) {
            System.out.println("No doctors found.");
            return;
        }
        System.out.println("Doctors:");
        doctors.forEach(System.out::println);
    }

    private static void createAppointment() {
        try {
            if (PATIENT_SERVICE.getAllPatients().isEmpty()) {
                System.out.println("No patients available. Add a patient first.");
                return;
            }
            if (DOCTOR_SERVICE.getAllDoctors().isEmpty()) {
                System.out.println("No doctors available. Add a doctor first.");
                return;
            }

            int patientId = readInt("Enter Patient ID: ");
            Patient patient = PATIENT_SERVICE.searchPatient(patientId);
            if (patient == null) {
                System.out.println("Patient not found.");
                return;
            }

            int doctorId = readInt("Enter Doctor ID: ");
            Doctor doctor = DOCTOR_SERVICE.searchById(doctorId);
            if (doctor == null) {
                System.out.println("Doctor not found.");
                return;
            }

            String dateText = readString("Enter Appointment Date (yyyy-MM-dd): ");
            LocalDate appointmentDate;
            try {
                appointmentDate = LocalDate.parse(dateText, DATE_FORMATTER);
            } catch (DateTimeParseException e) {
                System.out.println("Invalid date format. Use yyyy-MM-dd.");
                return;
            }

            Appointment appointment = APPOINTMENT_SERVICE.createAppointment(IdGenerator.getInstance().generateId(), patient, doctor, appointmentDate);
            System.out.println("Appointment Created Successfully. ID=" + appointment.getId());
        } catch (InvalidDataException e) {
            System.out.println("Unable to create appointment: " + e.getMessage());
        }
    }

    private static void viewAppointments() {
        List<Appointment> appointments = APPOINTMENT_SERVICE.getAllAppointments();
        if (appointments.isEmpty()) {
            System.out.println("No appointments found.");
            return;
        }
        System.out.println("Appointments:");
        appointments.forEach(System.out::println);
    }

    private static void cancelAppointment() {
        int appointmentId = readInt("Enter Appointment ID to cancel: ");
        try {
            APPOINTMENT_SERVICE.cancelAppointment(appointmentId);
            System.out.println("Appointment Cancelled Successfully.");
        } catch (InvalidDataException e) {
            System.out.println(e.getMessage());
        }
    }

    private static void generateBill() {
        int appointmentId = readInt("Enter Appointment ID to generate bill: ");
        Appointment appointment = APPOINTMENT_SERVICE.findById(appointmentId);
        if (appointment == null) {
            System.out.println("Appointment not found.");
            return;
        }
        if (appointment.getStatus() == AppointmentStatus.CANCELLED) {
            System.out.println("Cannot generate bill for a cancelled appointment.");
            return;
        }

        Bill bill = new ConsultationBill(IdGenerator.getInstance().generateId(), appointment.getPatient(), appointment.getDoctor());
        BillSummary summary = bill.summary();
        System.out.println("Bill generated successfully.");
        System.out.println("Bill ID: " + summary.getBillId());
        System.out.println("Patient ID: " + appointment.getPatient().getId());
        System.out.println("Doctor ID: " + appointment.getDoctor().getId());
        System.out.printf("Total: %.2f%n", summary.getTotalAmount());
        bill.printBill();
    }

    private static void loadPersistedData() {
        try {
            PATIENT_SERVICE.setPatients(CSVUtil.loadPatients("patients.csv"));
            DOCTOR_SERVICE.setDoctors(CSVUtil.loadDoctors("doctors.csv"));
            System.out.println("Loaded persisted data.");
        } catch (IOException e) {
            System.out.println("Unable to load persisted data: " + e.getMessage());
        }
    }

    private static void persistData() {
        try {
            CSVUtil.savePatients(PATIENT_SERVICE.getAllPatients(), "patients.csv");
            CSVUtil.saveDoctors(DOCTOR_SERVICE.getAllDoctors(), "doctors.csv");
        } catch (IOException e) {
            System.out.println("Unable to save data: " + e.getMessage());
        }
    }
}

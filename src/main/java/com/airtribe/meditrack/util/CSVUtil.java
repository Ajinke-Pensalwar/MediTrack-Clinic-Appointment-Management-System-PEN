package com.airtribe.meditrack.util;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

import com.airtribe.meditrack.entity.Doctor;
import com.airtribe.meditrack.entity.Patient;
import com.airtribe.meditrack.entity.Specialization;
import com.airtribe.meditrack.exception.InvalidDataException;

public class CSVUtil {

    public static void savePatients(List<Patient> patients, String filePath) throws IOException {
        Path path = Path.of(filePath);
        try (BufferedWriter writer = Files.newBufferedWriter(path)) {
            writer.write("id,name,phone,age,disease");
            writer.newLine();
            for (Patient patient : patients) {
                writer.write(String.format("%d,%s,%s,%d,%s",
                        patient.getId(),
                        escape(patient.getName()),
                        patient.getPhone(),
                        patient.getAge(),
                        escape(patient.getDisease())));
                writer.newLine();
            }
        }
    }

    public static List<Patient> loadPatients(String filePath) throws IOException {
        Path path = Path.of(filePath);
        List<Patient> patients = new ArrayList<>();
        if (!Files.exists(path)) {
            return patients;
        }
        try (BufferedReader reader = Files.newBufferedReader(path)) {
            String line = reader.readLine();
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(",", -1);
                if (parts.length < 5) {
                    continue;
                }
                int id = Integer.parseInt(parts[0]);
                String name = unescape(parts[1]);
                String phone = parts[2];
                int age = Integer.parseInt(parts[3]);
                String disease = unescape(parts[4]);
                try {
                    patients.add(new Patient(id, name, phone, age, disease));
                } catch (InvalidDataException e) {
                    // skip invalid row
                }
            }
        }
        return patients;
    }

    public static void saveDoctors(List<Doctor> doctors, String filePath) throws IOException {
        Path path = Path.of(filePath);
        try (BufferedWriter writer = Files.newBufferedWriter(path)) {
            writer.write("id,name,phone,specialization,fee");
            writer.newLine();
            for (Doctor doctor : doctors) {
                writer.write(String.format("%d,%s,%s,%s,%.2f",
                        doctor.getId(),
                        escape(doctor.getName()),
                        doctor.getPhone(),
                        doctor.getSpecialization().name(),
                        doctor.getConsultationFee()));
                writer.newLine();
            }
        }
    }

    public static List<Doctor> loadDoctors(String filePath) throws IOException {
        Path path = Path.of(filePath);
        List<Doctor> doctors = new ArrayList<>();
        if (!Files.exists(path)) {
            return doctors;
        }
        try (BufferedReader reader = Files.newBufferedReader(path)) {
            String line = reader.readLine();
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(",", -1);
                if (parts.length < 5) {
                    continue;
                }
                int id = Integer.parseInt(parts[0]);
                String name = unescape(parts[1]);
                String phone = parts[2];
                Specialization specialization = Specialization.valueOf(parts[3]);
                double fee = Double.parseDouble(parts[4]);
                try {
                    doctors.add(new Doctor(id, name, phone, specialization, fee));
                } catch (InvalidDataException e) {
                    // skip invalid row
                }
            }
        }
        return doctors;
    }

    private static String escape(String value) {
        return value.replace("\n", "\\n").replace(",", "\\,");
    }

    private static String unescape(String value) {
        return value.replace("\\,", ",").replace("\\n", "\n");
    }
}

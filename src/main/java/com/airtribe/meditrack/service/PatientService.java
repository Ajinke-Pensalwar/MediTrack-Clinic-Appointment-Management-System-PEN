package com.airtribe.meditrack.service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import com.airtribe.meditrack.entity.Patient;

public class PatientService {

    private final Map<Integer, Patient> patientsById = new HashMap<>();
    private final List<Patient> patients = new ArrayList<>();

    public void addPatient(Patient patient) {
        patients.add(patient);
        patientsById.put(patient.getId(), patient);
    }

    public Patient searchPatient(int id) {
        return patientsById.get(id);
    }

    public Patient searchPatient(String name) {
        return patients.stream()
                .filter(patient -> patient.getName().equalsIgnoreCase(name.trim()))
                .findFirst()
                .orElse(null);
    }

    public List<Patient> searchPatient(int age, String disease) {
        return patients.stream()
                .filter(patient -> patient.getAge() == age && patient.getDisease().equalsIgnoreCase(disease.trim()))
                .collect(Collectors.toList());
    }

    public List<Patient> getAllPatients() {
        return new ArrayList<>(patients);
    }

    public void setPatients(List<Patient> loadedPatients) {
        patients.clear();
        patientsById.clear();
        loadedPatients.forEach(this::addPatient);
    }
}

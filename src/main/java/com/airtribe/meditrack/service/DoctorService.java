package com.airtribe.meditrack.service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import com.airtribe.meditrack.entity.Doctor;
import com.airtribe.meditrack.entity.Specialization;
import com.airtribe.meditrack.interfaces.Searchable;

public class DoctorService implements Searchable<Doctor> {

    private final Map<Integer, Doctor> doctorsById = new HashMap<>();
    private final List<Doctor> doctors = new ArrayList<>();

    public void addDoctor(Doctor doctor) {
        doctors.add(doctor);
        doctorsById.put(doctor.getId(), doctor);
    }

    @Override
    public Doctor searchById(int id) {
        return doctorsById.get(id);
    }

    public List<Doctor> getAllDoctors() {
        return new ArrayList<>(doctors);
    }

    public List<Doctor> searchBySpecialization(Specialization specialization) {
        return doctors.stream()
                .filter(doctor -> doctor.getSpecialization() == specialization)
                .collect(Collectors.toList());
    }

    public double averageConsultationFee() {
        return doctors.stream().mapToDouble(Doctor::getConsultationFee).average().orElse(0.0);
    }

    public void setDoctors(List<Doctor> loadedDoctors) {
        doctors.clear();
        doctorsById.clear();
        loadedDoctors.forEach(this::addDoctor);
    }
}

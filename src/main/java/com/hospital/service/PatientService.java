
package com.hospital.service;

import com.hospital.model.Patient;
import com.hospital.repository.PatientRepository;

import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class PatientService {

    private final PatientRepository patientRepository;

    public PatientService(
            PatientRepository patientRepository) {
        this.patientRepository = patientRepository;
    }
    

    // Add new patient
    public Patient savePatient(Patient patient) {
        return patientRepository.save(patient);
    }

    // Get all patients
    public List<Patient> getAllPatients() {
        return patientRepository.findAll();
    }

    // Get patient by ID
    public Optional<Patient> getPatientById(Long id) {
        return patientRepository.findById(id);
    }

    // Search patient by first name
    // Search patient by first name or last name
    public List<Patient> searchPatients(String keyword) {
    return patientRepository
            .findByFirstNameContainingIgnoreCaseOrLastNameContainingIgnoreCase(
                    keyword, keyword);
}
    // Update patient
    public Patient updatePatient(
            Long id, Patient updatedPatient) {

        Patient patient = patientRepository.findById(id)
                .orElseThrow(() ->
                    new RuntimeException("Patient not found")
                );

        patient.setFirstName(updatedPatient.getFirstName());
        patient.setLastName(updatedPatient.getLastName());
        patient.setDob(updatedPatient.getDob());
        patient.setGender(updatedPatient.getGender());
        patient.setAddress(updatedPatient.getAddress());
        patient.setPhone(updatedPatient.getPhone());
        patient.setEmail(updatedPatient.getEmail());
        patient.setBloodGroup(updatedPatient.getBloodGroup());
        patient.setAllergies(updatedPatient.getAllergies());
        patient.setEmergencyContact(
            updatedPatient.getEmergencyContact()
        );

        return patientRepository.save(patient);
    }

    // Delete patient
    public void deletePatient(Long id) {
        patientRepository.deleteById(id);
    }
    
}

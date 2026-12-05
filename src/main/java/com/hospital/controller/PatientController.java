
package com.hospital.controller;

import com.hospital.model.Patient;
import com.hospital.service.PatientService;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/patients")
public class PatientController {

@GetMapping("/search")
public String searchPatients(
        @RequestParam("keyword") String keyword,
        Model model) {

    model.addAttribute(
            "patients",
            patientService.searchPatients(keyword)
    );

    model.addAttribute("keyword", keyword);

    return "patients/list";
}


    private final PatientService patientService;

    public PatientController(PatientService patientService) {
        this.patientService = patientService;
    }

    // Display all patients
    @GetMapping
    public String getAllPatients(Model model) {

        model.addAttribute(
            "patients",
            patientService.getAllPatients()
        );

        return "patients/list";
    }

    // Open patient registration page
    @GetMapping("/new")
    public String showRegistrationForm(Model model) {

        model.addAttribute("patient", new Patient());

        return "patients/register";
    }

    // Save patient
    @PostMapping("/save")
    public String savePatient(
            @ModelAttribute Patient patient) {

        patientService.savePatient(patient);

        return "redirect:/patients";
    }

    // Edit patient
    @GetMapping("/edit/{id}")
    public String editPatient(
            @PathVariable Long id, Model model) {

        Patient patient = patientService
                .getPatientById(id)
                .orElseThrow(() ->
                    new RuntimeException("Patient not found")
                );

        model.addAttribute("patient", patient);

        return "patients/edit";
    }

    // Update patient
    @PostMapping("/update/{id}")
    public String updatePatient(
            @PathVariable Long id,
            @ModelAttribute Patient patient) {

        patientService.updatePatient(id, patient);

        return "redirect:/patients";
    }

    // Delete patient
   @PostMapping("/delete/{id}")
    public String deletePatient(@PathVariable Long id) {

        patientService.deletePatient(id);

        return "redirect:/patients";
    }
}

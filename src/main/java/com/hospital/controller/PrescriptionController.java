
package com.hospital.controller;

import com.hospital.model.Prescription;
import com.hospital.service.PrescriptionService;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/prescriptions")
public class PrescriptionController {

    private final PrescriptionService prescriptionService;

    public PrescriptionController(
            PrescriptionService prescriptionService) {
        this.prescriptionService = prescriptionService;
    }

    // Display all prescriptions
    @GetMapping
    public String getAllPrescriptions(Model model) {
        model.addAttribute(
                "prescriptions",
                prescriptionService.getAllPrescriptions()
        );

        return "prescriptions/list";
    }

    // Open prescription form
    @GetMapping("/new")
    public String showPrescriptionForm(Model model) {
        model.addAttribute("prescription", new Prescription());

        return "prescriptions/register";
    }

    // Save prescription
    @PostMapping("/save")
    public String savePrescription(
            @ModelAttribute Prescription prescription) {

        prescriptionService.savePrescription(prescription);

        return "redirect:/prescriptions";
    }

    // Delete prescription
    @PostMapping("/delete/{id}")
    public String deletePrescription(@PathVariable Long id) {

        prescriptionService.deletePrescription(id);

        return "redirect:/prescriptions";
    }
}

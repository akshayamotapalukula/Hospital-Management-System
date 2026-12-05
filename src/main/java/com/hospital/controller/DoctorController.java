
package com.hospital.controller;

import com.hospital.model.Doctor;
import com.hospital.service.DoctorService;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
@RequestMapping("/doctors")
public class DoctorController {
    @GetMapping("/search")
public String searchDoctors(
        @RequestParam("keyword") String keyword,
        Model model) {

    model.addAttribute(
            "doctors",
            doctorService.searchDoctors(keyword)
    );

    model.addAttribute("keyword", keyword);

    return "doctors/list";
}

    private final DoctorService doctorService;

    public DoctorController(DoctorService doctorService) {
        this.doctorService = doctorService;
    }

    // Display all doctors
    @GetMapping
    public String listDoctors(Model model) {
        model.addAttribute("doctors",
                doctorService.getAllDoctors());

        return "doctors/list";
    }

    // Show doctor registration page
    @GetMapping("/new")
    public String showRegistrationForm(Model model) {
        model.addAttribute("doctor", new Doctor());

        return "doctors/register";
    }

    // Save doctor
    @PostMapping("/save")
    public String saveDoctor(@ModelAttribute Doctor doctor) {
        doctorService.saveDoctor(doctor);

        return "redirect:/doctors";
    }

    // Show doctor edit page
    @GetMapping("/edit/{id}")
    public String editDoctor(@PathVariable Long id,
                            Model model) {

        Doctor doctor = doctorService.getDoctorById(id)
                .orElseThrow(() ->
                        new RuntimeException("Doctor not found"));

        model.addAttribute("doctor", doctor);

        return "doctors/edit";
    }

    // Update doctor
    @PostMapping("/update/{id}")
    public String updateDoctor(@PathVariable Long id,
                              @ModelAttribute Doctor doctor) {

        doctorService.updateDoctor(id, doctor);

        return "redirect:/doctors";
    }

    // Delete doctor
    @PostMapping("/delete/{id}")
    public String deleteDoctor(@PathVariable Long id) {
        doctorService.deleteDoctor(id);

        return "redirect:/doctors";
    }
}

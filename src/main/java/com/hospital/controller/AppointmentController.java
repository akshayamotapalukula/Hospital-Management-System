
package com.hospital.controller;

import com.hospital.model.Appointment;
import com.hospital.model.Patient;
import com.hospital.model.Doctor;
import com.hospital.service.AppointmentService;
import com.hospital.service.PatientService;
import com.hospital.service.DoctorService;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/appointments")
public class AppointmentController {

    private final AppointmentService appointmentService;
    private final PatientService patientService;
    private final DoctorService doctorService;

    public AppointmentController(
            AppointmentService appointmentService,
            PatientService patientService,
            DoctorService doctorService) {

        this.appointmentService = appointmentService;
        this.patientService = patientService;
        this.doctorService = doctorService;
    }

    // Show all appointments
    @GetMapping
    public String listAppointments(Model model) {
        model.addAttribute("appointments",
                appointmentService.getAllAppointments());

        return "appointments/list";
    }

    // Show appointment registration form
    @GetMapping("/new")
    public String showAppointmentForm(Model model) {

        Appointment appointment = new Appointment();
        appointment.setPatient(new Patient());
        appointment.setDoctor(new Doctor());

        model.addAttribute("appointment", appointment);
        model.addAttribute("patients",
                patientService.getAllPatients());
        model.addAttribute("doctors",
                doctorService.getAllDoctors());

        return "appointments/register";
    }

    // Save appointment
    @PostMapping("/save")
    public String saveAppointment(
            @ModelAttribute Appointment appointment) {

        Long patientId = appointment.getPatient().getId();
        Long doctorId = appointment.getDoctor().getId();

        Patient patient = patientService.getPatientById(patientId)
                .orElseThrow(() ->
                        new RuntimeException("Patient not found"));

        Doctor doctor = doctorService.getDoctorById(doctorId)
                .orElseThrow(() ->
                        new RuntimeException("Doctor not found"));

        appointment.setPatient(patient);
        appointment.setDoctor(doctor);

        appointmentService.saveAppointment(appointment);

        return "redirect:/appointments";
    }

    // Show edit form
    @GetMapping("/edit/{id}")
    public String editAppointment(
            @PathVariable Long id, Model model) {

        Appointment appointment =
                appointmentService.getAppointmentById(id)
                .orElseThrow(() ->
                        new RuntimeException("Appointment not found"));

        model.addAttribute("appointment", appointment);
        model.addAttribute("patients",
                patientService.getAllPatients());
        model.addAttribute("doctors",
                doctorService.getAllDoctors());

        return "appointments/edit";
    }

    // Update appointment
    @PostMapping("/update/{id}")
    public String updateAppointment(
            @PathVariable Long id,
            @ModelAttribute Appointment appointment) {

        Long patientId = appointment.getPatient().getId();
        Long doctorId = appointment.getDoctor().getId();

        Patient patient = patientService.getPatientById(patientId)
                .orElseThrow(() ->
                        new RuntimeException("Patient not found"));

        Doctor doctor = doctorService.getDoctorById(doctorId)
                .orElseThrow(() ->
                        new RuntimeException("Doctor not found"));

        appointment.setPatient(patient);
        appointment.setDoctor(doctor);

        appointmentService.updateAppointment(id, appointment);

        return "redirect:/appointments";
    }

    // Delete appointment
    @PostMapping("/delete/{id}")
    public String deleteAppointment(@PathVariable Long id) {
        appointmentService.deleteAppointment(id);

        return "redirect:/appointments";
    }
}

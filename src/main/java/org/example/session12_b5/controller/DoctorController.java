package org.example.session12_b5.controller;

import org.example.session12_b5.model.Doctor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.ArrayList;
import java.util.List;

@Controller
@RequestMapping("/doctors")
public class DoctorController {
    private final List<Doctor> doctors = new ArrayList<>();
    @Value("${hospital.name}")
    private String hospitalName;
    @GetMapping
    public String list(Model model) {
        model.addAttribute("doctors", doctors);
        model.addAttribute("hospitalName", hospitalName);
        return "doctor-list";
    }
    @GetMapping("/add")
    public String showAdd(Model model) {
        model.addAttribute("doctor", new Doctor());
        return "doctor-form";
    }
    @PostMapping("/save")
    public String save(@ModelAttribute Doctor doctor) {
        doctors.add(doctor);
        return "redirect:/doctors";
    }
    
    @GetMapping("/edit")
    public String showEdit(@RequestParam String id, Model model) {
        Doctor doctor = doctors.stream()
                .filter(d -> d.getId().equals(id))
                .findFirst()
                .orElse(new Doctor());
        model.addAttribute("doctor", doctor);
        return "doctor-form";
    }
    
    @PostMapping("/update")
    public String update(@ModelAttribute Doctor doctor) {
        for (int i = 0; i < doctors.size(); i++) {
            if (doctors.get(i).getId().equals(doctor.getId())) {
                doctors.set(i, doctor);
                break;
            }
        }
        return "redirect:/doctors";
    }
    @GetMapping("/search")
    public String search(@RequestParam String phone, Model model) {
        List<Doctor> result = doctors.stream().filter(d -> d.getPhone().equals(phone)).toList();
        model.addAttribute("result", result);
        return "doctor-list";
    }
}

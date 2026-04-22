package org.example.session13_b5.controller;

import org.example.session13_b5.Service.PrescriptionService;
import org.example.session13_b5.model.Prescription;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/prescription")
public class PrescriptionController {
    @Autowired
    private PrescriptionService service;
    @GetMapping
    public String list(Model model) {
        model.addAttribute("list", service.getAll());
        return "prescription-list";
    }
    @GetMapping("/create")
    public String createForm(Model model) {
        model.addAttribute("prescription", new Prescription());
        return "prescription-form";
    }
    @PostMapping("/save")
    public String save(@ModelAttribute Prescription prescription) {
        service.save(prescription);
        return "redirect:/prescriptions";
    }
    @GetMapping("/search")
    public String search(@RequestParam String keyword, Model model) {
        model.addAttribute("list", service.search(keyword));
        return "prescription-list";
    }
}

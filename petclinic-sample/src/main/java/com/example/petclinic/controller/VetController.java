package com.example.petclinic.controller;

import com.example.petclinic.model.Veterinarian;
import com.example.petclinic.service.VetService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@Controller
@RequestMapping("/vets")
public class VetController {

    private final VetService vetService;

    public VetController(VetService vetService) {
        this.vetService = vetService;
    }

    @GetMapping
    public String listVets(Model model) {
        List<Veterinarian> vets = vetService.findAll();
        model.addAttribute("vets", vets);
        return "vets/list";
    }

    @GetMapping("/{id}")
    public String showVet(@PathVariable Long id, Model model) {
        Veterinarian vet = vetService.findById(id)
            .orElseThrow(() -> new RuntimeException("Veterinarian not found"));
        model.addAttribute("vet", vet);
        return "vets/details";
    }
}

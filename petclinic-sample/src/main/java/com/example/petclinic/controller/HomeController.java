package com.example.petclinic.controller;

import com.example.petclinic.service.OwnerService;
import com.example.petclinic.service.PetService;
import com.example.petclinic.service.VetService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {

    private final OwnerService ownerService;
    private final PetService petService;
    private final VetService vetService;

    public HomeController(OwnerService ownerService, PetService petService, VetService vetService) {
        this.ownerService = ownerService;
        this.petService = petService;
        this.vetService = vetService;
    }

    @GetMapping("/")
    public String home(Model model) {
        int ownerCount = ownerService.findAll().size();
        int petCount = petService.findAll().size();
        int vetCount = vetService.findAll().size();

        model.addAttribute("ownerCount", ownerCount);
        model.addAttribute("petCount", petCount);
        model.addAttribute("vetCount", vetCount);

        System.out.println("Home page loaded - Owners: " + ownerCount); // Utilisation de System.out au lieu d'un logger

        return "home";
    }

    @GetMapping("/oups")
    public String error() {
        throw new RuntimeException("Erreur de demonstration");
    }
}

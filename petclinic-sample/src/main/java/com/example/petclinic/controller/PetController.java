package com.example.petclinic.controller;

import com.example.petclinic.model.Pet;
import com.example.petclinic.service.PetService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@Controller
@RequestMapping("/pets")
public class PetController {

    private final PetService petService;

    public PetController(PetService petService) {
        this.petService = petService;
    }

    @GetMapping
    public String listPets(Model model) {
        List<Pet> pets = petService.findAll();
        model.addAttribute("pets", pets);
        return "pets/list";
    }

    @GetMapping("/{id}")
    public String showPet(@PathVariable Long id, Model model) {
        Pet pet = petService.findById(id)
            .orElseThrow(() -> new RuntimeException("Pet not found"));
        model.addAttribute("pet", pet);
        return "pets/details";
    }

    @GetMapping("/new")
    public String newPetForm(Model model) {
        model.addAttribute("pet", new Pet());
        return "pets/form";
    }

    @PostMapping("/new")
    public String createPet(@ModelAttribute Pet pet) {
        petService.save(pet);
        return "redirect:/pets/" + pet.getId();
    }
}

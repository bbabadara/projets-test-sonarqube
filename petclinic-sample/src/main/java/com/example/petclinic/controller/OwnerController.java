package com.example.petclinic.controller;

import com.example.petclinic.model.Owner;
import com.example.petclinic.service.OwnerService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@Controller
@RequestMapping("/owners")
public class OwnerController {

    private final OwnerService ownerService;

    public OwnerController(OwnerService ownerService) {
        this.ownerService = ownerService;
    }

    @GetMapping
    public String listOwners(@RequestParam(required = false) String lastName, Model model) {
        List<Owner> owners;
        if (lastName != null && !lastName.isEmpty()) {
            owners = ownerService.findByLastName(lastName);
        } else {
            owners = ownerService.findAll();
        }
        model.addAttribute("owners", owners);
        return "owners/list";
    }

    @GetMapping("/{id}")
    public String showOwner(@PathVariable Long id, Model model) {
        Owner owner = ownerService.findById(id)
            .orElseThrow(() -> new RuntimeException("Owner not found"));
        model.addAttribute("owner", owner);
        return "owners/details";
    }

    @GetMapping("/new")
    public String newOwnerForm(Model model) {
        model.addAttribute("owner", new Owner());
        return "owners/form";
    }

    @PostMapping("/new")
    public String createOwner(@ModelAttribute Owner owner) {
        ownerService.save(owner);
        return "redirect:/owners/" + owner.getId();
    }

    @GetMapping("/{id}/edit")
    public String editOwnerForm(@PathVariable Long id, Model model) {
        Owner owner = ownerService.findById(id)
            .orElseThrow(() -> new RuntimeException("Owner not found"));
        model.addAttribute("owner", owner);
        return "owners/form";
    }

    @PostMapping("/{id}/edit")
    public String updateOwner(@PathVariable Long id, @ModelAttribute Owner owner) {
        ownerService.update(id, owner);
        return "redirect:/owners/" + id;
    }

    @PostMapping("/{id}/delete")
    public String deleteOwner(@PathVariable Long id) {
        ownerService.delete(id);
        return "redirect:/owners";
    }
}

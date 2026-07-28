package com.example.petclinic;

import com.example.petclinic.model.Owner;
import com.example.petclinic.model.Pet;
import com.example.petclinic.model.Veterinarian;
import com.example.petclinic.repository.OwnerRepository;
import com.example.petclinic.repository.PetRepository;
import com.example.petclinic.repository.VeterinarianRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.time.LocalDate;

@Component
public class DataInitializer implements CommandLineRunner {

    private final OwnerRepository ownerRepository;
    private final PetRepository petRepository;
    private final VeterinarianRepository vetRepository;

    public DataInitializer(OwnerRepository ownerRepository, PetRepository petRepository,
                           VeterinarianRepository vetRepository) {
        this.ownerRepository = ownerRepository;
        this.petRepository = petRepository;
        this.vetRepository = vetRepository;
    }

    @Override
    public void run(String... args) {
        // Création des propriétaires
        Owner owner1 = new Owner("Jean", "Dupont", "10 Rue de Paris", "Paris", "0123456789");
        ownerRepository.save(owner1);

        Owner owner2 = new Owner("Marie", "Martin", "25 Avenue des Lilas", "Lyon", "0987654321");
        ownerRepository.save(owner2);

        // Création des animaux
        Pet pet1 = new Pet("Rex", LocalDate.of(2020, 3, 15), "Chien", owner1);
        petRepository.save(pet1);

        Pet pet2 = new Pet("Mimi", LocalDate.of(2022, 7, 20), "Chat", owner1);
        petRepository.save(pet2);

        Pet pet3 = new Pet("Tweety", LocalDate.of(2023, 1, 10), "Oiseau", owner2);
        petRepository.save(pet3);

        owner1.addPet(pet1);
        owner1.addPet(pet2);
        owner2.addPet(pet3);
        ownerRepository.save(owner1);
        ownerRepository.save(owner2);

        // Création des vétérinaires
        vetRepository.save(new Veterinarian("Sophie", "Bernard", "Chirurgie"));
        vetRepository.save(new Veterinarian("Pierre", "Dubois", "Médecine interne"));

        System.out.println("Données d'exemple initialisées avec succès !");
    }
}

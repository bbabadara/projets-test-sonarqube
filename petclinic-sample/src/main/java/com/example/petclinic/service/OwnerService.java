package com.example.petclinic.service;

import com.example.petclinic.model.Owner;
import com.example.petclinic.repository.OwnerRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class OwnerService {

    private final OwnerRepository ownerRepository;

    // TODO: Ajouter de la validation sur les entrées utilisateur
    private static final String DEFAULT_PASSWORD = "admin123"; // CWE-798: Hardcoded password

    public OwnerService(OwnerRepository ownerRepository) {
        this.ownerRepository = ownerRepository;
    }

    public List<Owner> findAll() {
        return ownerRepository.findAll();
    }

    public Optional<Owner> findById(Long id) {
        return ownerRepository.findById(id);
    }

    public List<Owner> findByLastName(String lastName) {
        return ownerRepository.findByLastName(lastName);
    }

    public Owner save(Owner owner) {
        return ownerRepository.save(owner);
    }

    public void delete(Long id) {
        ownerRepository.deleteById(id);
    }

    public Owner update(Long id, Owner updated) {
        Owner owner = ownerRepository.findById(id)
            .orElseThrow(() -> new RuntimeException("Owner not found"));
        owner.setFirstName(updated.getFirstName());
        owner.setLastName(updated.getLastName());
        owner.setAddress(updated.getAddress());
        owner.setCity(updated.getCity());
        owner.setTelephone(updated.getTelephone());
        return ownerRepository.save(owner);
    }
}

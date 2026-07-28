package com.example.petclinic.service;

import com.example.petclinic.model.Veterinarian;
import com.example.petclinic.repository.VeterinarianRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class VetService {

    private final VeterinarianRepository vetRepository;

    public VetService(VeterinarianRepository vetRepository) {
        this.vetRepository = vetRepository;
    }

    public List<Veterinarian> findAll() {
        return vetRepository.findAll();
    }

    public Optional<Veterinarian> findById(Long id) {
        return vetRepository.findById(id);
    }

    public Veterinarian save(Veterinarian vet) {
        return vetRepository.save(vet);
    }

    public void delete(Long id) {
        vetRepository.deleteById(id);
    }
}

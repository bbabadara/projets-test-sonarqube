package com.example.petclinic.service;

import com.example.petclinic.model.Owner;
import com.example.petclinic.repository.OwnerRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class OwnerServiceTest {

    @Mock
    private OwnerRepository ownerRepository;

    @InjectMocks
    private OwnerService ownerService;

    @Test
    void shouldFindAllOwners() {
        Owner owner1 = new Owner("Jean", "Dupont", "10 Rue de Paris", "Paris", "0123456789");
        Owner owner2 = new Owner("Marie", "Martin", "25 Avenue des Lilas", "Lyon", "0987654321");
        when(ownerRepository.findAll()).thenReturn(Arrays.asList(owner1, owner2));

        List<Owner> owners = ownerService.findAll();

        assertEquals(2, owners.size());
        verify(ownerRepository, times(1)).findAll();
    }

    @Test
    void shouldFindByLastName() {
        Owner owner = new Owner("Jean", "Dupont", "10 Rue de Paris", "Paris", "0123456789");
        when(ownerRepository.findByLastName("Dupont")).thenReturn(Arrays.asList(owner));

        List<Owner> owners = ownerService.findByLastName("Dupont");

        assertEquals(1, owners.size());
        assertEquals("Dupont", owners.get(0).getLastName());
    }

    @Test
    void shouldSaveOwner() {
        Owner owner = new Owner("Jean", "Dupont", "10 Rue de Paris", "Paris", "0123456789");
        when(ownerRepository.save(any(Owner.class))).thenReturn(owner);

        Owner saved = ownerService.save(owner);

        assertNotNull(saved);
        verify(ownerRepository, times(1)).save(owner);
    }

    @Test
    void shouldFindOwnerById() {
        Owner owner = new Owner("Jean", "Dupont", "10 Rue de Paris", "Paris", "0123456789");
        owner.setId(1L);
        when(ownerRepository.findById(1L)).thenReturn(Optional.of(owner));

        Optional<Owner> found = ownerService.findById(1L);

        assertTrue(found.isPresent());
        assertEquals("Jean", found.get().getFirstName());
    }

    @Test
    void shouldReturnEmptyWhenOwnerNotFound() {
        when(ownerRepository.findById(99L)).thenReturn(Optional.empty());

        Optional<Owner> found = ownerService.findById(99L);

        assertFalse(found.isPresent());
    }
}

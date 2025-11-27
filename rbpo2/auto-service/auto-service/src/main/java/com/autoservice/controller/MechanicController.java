package com.autoservice.controller;

import com.autoservice.model.Mechanic;
import com.autoservice.service.MechanicService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/mechanics")
@RequiredArgsConstructor
public class MechanicController {

    private final MechanicService mechanicService;

    @GetMapping
    public ResponseEntity<List<Mechanic>> getAllMechanics() {
        List<Mechanic> mechanics = mechanicService.findAll();
        return ResponseEntity.ok(mechanics);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Mechanic> getMechanicById(@PathVariable Long id) {
        Optional<Mechanic> mechanic = mechanicService.findById(id);
        return mechanic.map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<Mechanic> createMechanic(@Valid @RequestBody Mechanic mechanic) {
        Mechanic savedMechanic = mechanicService.save(mechanic);
        return ResponseEntity.status(HttpStatus.CREATED).body(savedMechanic);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Mechanic> updateMechanic(@PathVariable Long id,
                                                   @Valid @RequestBody Mechanic mechanicDetails) {
        Optional<Mechanic> existingMechanic = mechanicService.findById(id);
        if (existingMechanic.isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        Mechanic mechanic = existingMechanic.get();
        mechanic.setFirstName(mechanicDetails.getFirstName());
        mechanic.setLastName(mechanicDetails.getLastName());
        mechanic.setSpecialization(mechanicDetails.getSpecialization());
        mechanic.setHireDate(mechanicDetails.getHireDate());

        Mechanic updatedMechanic = mechanicService.save(mechanic);
        return ResponseEntity.ok(updatedMechanic);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteMechanic(@PathVariable Long id) {
        if (mechanicService.findById(id).isEmpty()) {
            return ResponseEntity.notFound().build();
        }
        mechanicService.deleteById(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/specialization/{specialization}")
    public ResponseEntity<List<Mechanic>> getMechanicsBySpecialization(@PathVariable String specialization) {
        List<Mechanic> mechanics = mechanicService.findBySpecialization(specialization);
        return ResponseEntity.ok(mechanics);
    }
}
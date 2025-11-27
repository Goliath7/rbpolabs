package com.autoservice.controller;

import com.autoservice.model.Part;
import com.autoservice.service.PartService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/parts")
@RequiredArgsConstructor
public class PartController {

    private final PartService partService;

    @GetMapping
    public ResponseEntity<List<Part>> getAllParts() {
        List<Part> parts = partService.findAll();
        return ResponseEntity.ok(parts);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Part> getPartById(@PathVariable Long id) {
        Optional<Part> part = partService.findById(id);
        return part.map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<Part> createPart(@Valid @RequestBody Part part) {
        // Проверяем уникальность partNumber
        if (partService.existsByPartNumber(part.getPartNumber())) {
            return ResponseEntity.badRequest().build();
        }

        Part savedPart = partService.save(part);
        return ResponseEntity.status(HttpStatus.CREATED).body(savedPart);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Part> updatePart(@PathVariable Long id,
                                           @Valid @RequestBody Part partDetails) {
        Optional<Part> existingPart = partService.findById(id);
        if (existingPart.isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        Part part = existingPart.get();
        part.setPartNumber(partDetails.getPartNumber());
        part.setName(partDetails.getName());
        part.setDescription(partDetails.getDescription());
        part.setPrice(partDetails.getPrice());
        part.setStockQuantity(partDetails.getStockQuantity());

        Part updatedPart = partService.save(part);
        return ResponseEntity.ok(updatedPart);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletePart(@PathVariable Long id) {
        if (partService.findById(id).isEmpty()) {
            return ResponseEntity.notFound().build();
        }
        partService.deleteById(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/part-number/{partNumber}")
    public ResponseEntity<Part> getPartByPartNumber(@PathVariable String partNumber) {
        Optional<Part> part = partService.findByPartNumber(partNumber);
        return part.map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PatchMapping("/{id}/stock")
    public ResponseEntity<Part> updateStockQuantity(@PathVariable Long id,
                                                    @RequestBody Integer newQuantity) {
        Optional<Part> existingPart = partService.findById(id);
        if (existingPart.isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        Part part = existingPart.get();
        part.setStockQuantity(newQuantity);

        Part updatedPart = partService.save(part);
        return ResponseEntity.ok(updatedPart);
    }
}

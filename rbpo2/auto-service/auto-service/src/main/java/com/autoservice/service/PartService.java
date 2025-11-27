package com.autoservice.service;

import com.autoservice.model.Part;
import com.autoservice.repository.PartRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class PartService {

    private final PartRepository partRepository;

    public List<Part> findAll() {
        return partRepository.findAll();
    }

    public Optional<Part> findById(Long id) {
        return partRepository.findById(id);
    }

    public Part save(Part part) {
        return partRepository.save(part);
    }

    public void deleteById(Long id) {
        partRepository.deleteById(id);
    }

    public boolean existsByPartNumber(String partNumber) {
        return partRepository.existsByPartNumber(partNumber);
    }

    public Optional<Part> findByPartNumber(String partNumber) {
        return partRepository.findByPartNumber(partNumber);
    }
}

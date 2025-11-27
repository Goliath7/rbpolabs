package com.autoservice.service;

import com.autoservice.model.Mechanic;
import com.autoservice.repository.MechanicRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class MechanicService {

    private final MechanicRepository mechanicRepository;

    public List<Mechanic> findAll() {
        return mechanicRepository.findAll();
    }

    public Optional<Mechanic> findById(Long id) {
        return mechanicRepository.findById(id);
    }

    public Mechanic save(Mechanic mechanic) {
        return mechanicRepository.save(mechanic);
    }

    public void deleteById(Long id) {
        mechanicRepository.deleteById(id);
    }

    public List<Mechanic> findBySpecialization(String specialization) {
        return mechanicRepository.findBySpecialization(specialization);
    }
}

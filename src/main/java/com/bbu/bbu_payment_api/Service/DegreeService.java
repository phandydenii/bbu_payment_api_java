package com.bbu.bbu_payment_api.Service;

import com.bbu.bbu_payment_api.Entity.Degrees;
import com.bbu.bbu_payment_api.Repository.DegreeRepository;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class DegreeService {
    private final DegreeRepository degreeRepository;

    public DegreeService(DegreeRepository degreeRepository) {
        this.degreeRepository = degreeRepository;
    }

    public Object getAllDegrees() {
        return degreeRepository.findAll();
    }

    public Optional<Degrees> getDegree(int id) {
        return degreeRepository.findById(id);
    }

    public Degrees saveDegree(Degrees degrees) {
        return degreeRepository.save(degrees);
    }

    public void deleteById(int id) {
        degreeRepository.deleteById(id);
    }
}

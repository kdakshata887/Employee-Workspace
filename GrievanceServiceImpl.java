package com.example.project.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.project.model.Grievance;
import com.example.project.repository.GrievanceRepository;

@Service
public class GrievanceServiceImpl implements GrievanceService {

    @Autowired
    private GrievanceRepository grievanceRepository;

    @Override
    public Grievance saveGrievance(Grievance grievance) {
        return grievanceRepository.save(grievance);
    }

    @Override
    public List<Grievance> getAllGrievances() {
        return grievanceRepository.findAll();
    }

    @Override
    public Grievance getGrievanceById(Long id) {
        return grievanceRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Grievance not found"));
    }

    @Override
    public Grievance updateGrievance(Long id, Grievance grievance) {
        Grievance existing = getGrievanceById(id);
        existing.setTitle(grievance.getTitle());
        existing.setDescription(grievance.getDescription());
        existing.setPriority(grievance.getPriority());
        return grievanceRepository.save(existing);
    }

    @Override
    public void deleteGrievance(Long id) {
        grievanceRepository.deleteById(id);
    }
}

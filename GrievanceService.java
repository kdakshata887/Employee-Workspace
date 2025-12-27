package com.example.project.service;

import java.util.List;
import com.example.project.model.Grievance;

public interface GrievanceService {

    Grievance saveGrievance(Grievance grievance);

    List<Grievance> getAllGrievances();

    Grievance getGrievanceById(Long id);

    Grievance updateGrievance(Long id, Grievance grievance);

    void deleteGrievance(Long id);
}

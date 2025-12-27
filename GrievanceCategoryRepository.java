package com.example.project.repository;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.example.project.model.GrievanceCategory;

@Repository
public interface GrievanceCategoryRepository extends JpaRepository<GrievanceCategory, Long> {

    List<GrievanceCategory> findByCategoryNameContainingIgnoreCase(String keyword);
}

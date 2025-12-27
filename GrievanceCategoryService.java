package com.example.project.service;

import java.util.List;
import com.example.project.model.GrievanceCategory;

public interface GrievanceCategoryService {

    GrievanceCategory saveCategory(GrievanceCategory category);

    List<GrievanceCategory> getAllCategories();

    GrievanceCategory getCategoryById(Long id);

    GrievanceCategory updateCategory(Long id, GrievanceCategory category);

    List<GrievanceCategory> searchByKeyword(String keyword);
}

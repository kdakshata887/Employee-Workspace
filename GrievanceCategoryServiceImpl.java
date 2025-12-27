package com.example.project.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.project.model.GrievanceCategory;
import com.example.project.repository.GrievanceCategoryRepository;

@Service
public class GrievanceCategoryServiceImpl implements GrievanceCategoryService {

    @Autowired
    private GrievanceCategoryRepository repository;

    @Override
    public GrievanceCategory saveCategory(GrievanceCategory category) {
        return repository.save(category);
    }

    @Override
    public List<GrievanceCategory> getAllCategories() {
        return repository.findAll();
    }

    @Override
    public GrievanceCategory getCategoryById(Long id) {
        return repository.findById(id).orElseThrow();
    }

    @Override
    public GrievanceCategory updateCategory(Long id, GrievanceCategory category) {
        GrievanceCategory existing = getCategoryById(id);
        existing.setCategoryName(category.getCategoryName());
        existing.setDescription(category.getDescription());
        return repository.save(existing);
    }

    @Override
    public List<GrievanceCategory> searchByKeyword(String keyword) {
        return repository.findByCategoryNameContainingIgnoreCase(keyword);
    }
}

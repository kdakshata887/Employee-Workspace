package com.example.project.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

import com.example.project.model.GrievanceCategory;
import com.example.project.service.GrievanceCategoryService;

@RestController
@RequestMapping("/api/grievance-categories")
public class GrievanceCategoryController {

    @Autowired
    private GrievanceCategoryService service;

    @PostMapping
    public ResponseEntity<GrievanceCategory> add(@RequestBody GrievanceCategory category) {
        return new ResponseEntity<>(service.saveCategory(category), HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<GrievanceCategory>> getAll() {
        return ResponseEntity.ok(service.getAllCategories());
    }

    @GetMapping("/{id}")
    public ResponseEntity<GrievanceCategory> getById(@PathVariable Long id) {
        return ResponseEntity.ok(service.getCategoryById(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<GrievanceCategory> update(
            @PathVariable Long id,
            @RequestBody GrievanceCategory category) {
        return ResponseEntity.ok(service.updateCategory(id, category));
    }

    @GetMapping("/search/{keyword}")
    public ResponseEntity<List<GrievanceCategory>> search(@PathVariable String keyword) {
        return ResponseEntity.ok(service.searchByKeyword(keyword));
    }
}

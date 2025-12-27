package com.example.project.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

import com.example.project.model.Grievance;
import com.example.project.service.GrievanceService;

@RestController
@RequestMapping("/api/grievances")
public class GrievanceController {

    @Autowired
    private GrievanceService grievanceService;

    @PostMapping
    public ResponseEntity<Grievance> create(@RequestBody(required = false) Grievance grievance) {
        if (grievance == null) {
            return ResponseEntity.badRequest().build();
        }
        return new ResponseEntity<>(grievanceService.saveGrievance(grievance), HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<Grievance>> getAll() {
        List<Grievance> list = grievanceService.getAllGrievances();
        return list.isEmpty() ? ResponseEntity.noContent().build() : ResponseEntity.ok(list);
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> getById(@PathVariable Long id) {
        try {
            return ResponseEntity.ok(grievanceService.getGrievanceById(id));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("Grievance not found");
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<Grievance> update(
            @PathVariable Long id,
            @RequestBody Grievance grievance) {
        return ResponseEntity.ok(grievanceService.updateGrievance(id, grievance));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        grievanceService.deleteGrievance(id);
        return ResponseEntity.noContent().build();
    }
}

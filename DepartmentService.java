package com.example.project.service;

import java.util.List;
import org.springframework.data.domain.Page;
import com.example.project.model.Department;

public interface DepartmentService {

    Department saveDepartment(Department department);

    List<Department> getAllDepartments();

    Department getDepartmentById(Long id);

    Department updateDepartment(Long id, Department department);

    Page<Department> getDepartmentsWithPagination(int page, int size);
}

package com.iheb.gestion_universite.department;

import com.iheb.gestion_universite.department.dto.AddDepartmentRequest;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class DepartmentService {

    private final DepartmentRepo departmentRepository;

    @Transactional
    public DepartmentEntity createDepartment (AddDepartmentRequest department) {

        checkIfDepartmentNameExists(department.departmentName());
        DepartmentEntity departmentEntity = new DepartmentEntity();
        departmentEntity.setDepartmentName(department.departmentName()
                .toUpperCase());

        return departmentRepository.save(departmentEntity);

    }

    public DepartmentEntity getDepartmentById (Long id) {

        return departmentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Department not found with id: " + id));
    }

    public List<DepartmentEntity> getAllDepartments () {

        return departmentRepository.findAll();
    }

    @Transactional
    public DepartmentEntity updateDepartment (Long id, AddDepartmentRequest updatedDepartment) {
        checkIfDepartmentNameExists(updatedDepartment.departmentName());
        DepartmentEntity existingDepartment = getDepartmentById(id);
        existingDepartment.setDepartmentName(updatedDepartment.departmentName().toUpperCase());
        return departmentRepository.save(existingDepartment);
    }

    public void deleteDepartment (Long id) {

        DepartmentEntity existingDepartment = getDepartmentById(id);
        departmentRepository.delete(existingDepartment);
    }

    private void checkIfDepartmentNameExists (String departmentName) {

        if (departmentRepository.existsByDepartmentName(departmentName.toUpperCase())) {
            throw new RuntimeException("Department name already exists: " + departmentName);
        }

    }

}

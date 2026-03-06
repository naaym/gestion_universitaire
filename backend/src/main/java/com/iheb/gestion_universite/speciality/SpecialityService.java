package com.iheb.gestion_universite.speciality;

import com.iheb.gestion_universite.department.DepartmentEntity;
import com.iheb.gestion_universite.department.DepartmentRepo;
import com.iheb.gestion_universite.speciality.dto.AddSpecialityRequest;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class SpecialityService {

    private final SpecialityRepository specialityRepository;

    private final DepartmentRepo departmentRepo;

    @Transactional
    public SpecialityEntity addSpeciality (Long departmentId,AddSpecialityRequest request) {

        checkIfSpecialityNameExists(request.specialityName());
        DepartmentEntity department = departmentRepo.findById(departmentId)
                .orElseThrow(() -> new RuntimeException("Department not found with id: " + departmentId));

        SpecialityEntity speciality = new SpecialityEntity();
        speciality.setSpecialityName(request.specialityName());
        speciality.setDepartment(department);
        return specialityRepository.save(speciality);
    }
    public SpecialityEntity updateSpeciality (Long specialityId, AddSpecialityRequest request) {
        checkIfSpecialityNameExists(request.specialityName());
        SpecialityEntity existingSpeciality = specialityRepository.findById(specialityId)
                .orElseThrow(() -> new RuntimeException("Speciality not found with id: " + specialityId));
        existingSpeciality.setSpecialityName(request.specialityName().toUpperCase());
        return specialityRepository.save(existingSpeciality);
    }

    private void checkIfSpecialityNameExists (String specialityName) {

        if (specialityRepository.existsBySpecialityName(specialityName.toUpperCase())) {
            throw new RuntimeException("Speciality name already exists: " + specialityName);
        }
    }

    public void updateSpecialityDepartment (Long specialityId, Long departmentId) {
        SpecialityEntity speciality = specialityRepository.findById(specialityId)
                .orElseThrow(() -> new RuntimeException("Speciality not found with id: " + specialityId));
        DepartmentEntity department = departmentRepo.findById(departmentId)
                .orElseThrow(() -> new RuntimeException("Department not found with id: " + departmentId));
        speciality.setDepartment(department);
        specialityRepository.save(speciality);

    }
}

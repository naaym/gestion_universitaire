package com.iheb.gestion_universite.acadmeic_level;

import com.iheb.gestion_universite.acadmeic_level.dto.AddAcademicLevelRequest;
import com.iheb.gestion_universite.speciality.SpecialityEntity;
import com.iheb.gestion_universite.speciality.SpecialityRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AcademicLevelService {

    private final AcademicLevelRepo academicLevelRepo;

    private final SpecialityRepository specialityRepository;

    public AcademicLevelEntity createAcademicLevel (Long specialityId, AddAcademicLevelRequest request) {

        checkIfAcademicLevelAndSpecialityExist(request.name(), specialityId, request.academicYear());
        SpecialityEntity speciality = specialityRepository.findById(specialityId)
                .orElseThrow(() -> new RuntimeException("Speciality not found with id: " + specialityId));
        AcademicLevelEntity academicLevelEntity = new AcademicLevelEntity();
        academicLevelEntity.setAcademicName(request.name());
        academicLevelEntity.setSpeciality(speciality);
        academicLevelEntity.setAcademicYear(request.academicYear());

        return academicLevelRepo.save(academicLevelEntity);
    }
    public AcademicLevelEntity getAcademicLevelById (Long id) {
        return academicLevelRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Academic level not found with id: " + id));
    }
    public AcademicLevelEntity updateAcademicLevel (Long id, AddAcademicLevelRequest request) {
        AcademicLevelEntity academicLevelEntity = getAcademicLevelById(id);
        checkIfAcademicLevelAndSpecialityExist(request.name(), academicLevelEntity.getSpeciality().getId(), request.academicYear());
        academicLevelEntity.setAcademicName(request.name());
        academicLevelEntity.setAcademicYear(request.academicYear());
        return academicLevelRepo.save(academicLevelEntity);
    }

    void checkIfAcademicLevelAndSpecialityExist (String name, Long specialityId, String academicYear) {

        if (academicLevelRepo.existsByAcademicNameAndSpecialityIdAndAcademicYear(name, specialityId, academicYear)) {
            throw new RuntimeException("cannot have two academic levels with the same name in the same speciality");
        }
    }

}

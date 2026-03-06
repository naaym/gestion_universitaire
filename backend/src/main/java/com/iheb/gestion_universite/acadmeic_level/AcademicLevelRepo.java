package com.iheb.gestion_universite.acadmeic_level;

import org.springframework.data.jpa.repository.JpaRepository;

public interface AcademicLevelRepo extends JpaRepository<AcademicLevelEntity, Long> {
    boolean existsByAcademicNameAndSpecialityIdAndAcademicYear(String name, Long specialityId, String academicYear);


}

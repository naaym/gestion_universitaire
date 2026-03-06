package com.iheb.gestion_universite.enrollment;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface EnrollmentRepo extends JpaRepository<EnrollmentEntity,Long> {
    boolean existsByStudent_IdAndStatus(Long studentId, EnrollmentStatus status);

}

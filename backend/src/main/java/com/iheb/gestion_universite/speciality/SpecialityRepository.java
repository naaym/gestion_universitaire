package com.iheb.gestion_universite.speciality;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface SpecialityRepository  extends JpaRepository<SpecialityEntity, Long>
{
Optional<SpecialityEntity> findBySpecialityName(String specialityName);
boolean existsBySpecialityName(String specialityName);
}

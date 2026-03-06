package com.iheb.gestion_universite.department;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface DepartmentRepo extends JpaRepository<DepartmentEntity,Long> {
   boolean existsByDepartmentName(String name);


}

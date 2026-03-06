package com.iheb.gestion_universite.group;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface GroupRepository  extends JpaRepository<GroupEntity,Long> {
    Optional<GroupEntity> findByGroupName(String name);
    boolean existsByGroupNameAndAcademicLevelId(String groupName, Long academicLevelId);

}

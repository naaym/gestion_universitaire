package com.iheb.gestion_universite.teaching_assignment;

import org.springframework.data.jpa.repository.JpaRepository;

public interface TeachingAssignmentRepository  extends JpaRepository<TeachingAssignmentEntity,Long> {
    boolean existsByTeacherIdAndGroupIdAndSubjectIdAndPeriod(Long teacherId, Long groupId, Long subjectId, Period period);

}

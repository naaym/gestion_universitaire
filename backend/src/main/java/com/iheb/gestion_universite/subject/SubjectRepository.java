package com.iheb.gestion_universite.subject;

import org.springframework.data.jpa.repository.JpaRepository;

public interface SubjectRepository  extends JpaRepository<SubjectEntity, Long> {
  boolean existsBySubjectName(String subjectName);
}

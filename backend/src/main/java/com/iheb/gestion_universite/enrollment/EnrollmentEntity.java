package com.iheb.gestion_universite.enrollment;


import com.iheb.gestion_universite.group.GroupEntity;
import com.iheb.gestion_universite.student.StudentEntity;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Entity
@Getter
@Setter
@Table (name = "enrollments")
public class EnrollmentEntity {

    @Id
    @GeneratedValue (strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn (name = "student_id")
    private StudentEntity student;

    @ManyToOne
    @JoinColumn(name = "group_id")
    private GroupEntity group;

    @Enumerated (EnumType.STRING)
    private EnrollmentStatus status = EnrollmentStatus.ACTIVE;

    private LocalDate enrollmentDate; // date elli e student inscrit fe class , khater ynajem etudiant inscrit fel fac mais mezel me famech group


}

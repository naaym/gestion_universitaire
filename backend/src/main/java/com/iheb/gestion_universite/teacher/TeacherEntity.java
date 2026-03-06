package com.iheb.gestion_universite.teacher;

import com.iheb.gestion_universite.department.DepartmentEntity;
import com.iheb.gestion_universite.speciality.SpecialityEntity;
import com.iheb.gestion_universite.teaching_assignment.TeachingAssignmentEntity;
import com.iheb.gestion_universite.user.UserEntity;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.Instant;
import java.time.LocalDate;
import java.util.Set;

@Entity
@Getter
@Setter
@Table(name = "teachers")
public class TeacherEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true, nullable = false)
    private String matricule;

    private String firstName;

    private String lastName;

    private String gender;

    @Column(unique = true)
    private String cin;

    private String phone;

    private String grade;

    private LocalDate hireDate;

    @ManyToOne
    @JoinColumn(name = "id_department")
    private DepartmentEntity department;

    @ManyToOne
    @JoinColumn(name = "speciality_id")
    private SpecialityEntity speciality;

    @OneToOne(cascade = {CascadeType.PERSIST,
            CascadeType.MERGE})
    private UserEntity user;

    @OneToMany(mappedBy = "teacher")
    private Set<TeachingAssignmentEntity> teachingAssignmentEntities;

    private Instant createdAt = Instant.now();

}

package com.iheb.gestion_universite.teaching_assignment;


import com.iheb.gestion_universite.group.GroupEntity;
import com.iheb.gestion_universite.subject.SubjectEntity;
import com.iheb.gestion_universite.teacher.TeacherEntity;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
@Table(name = "teaching_assignment")
public class TeachingAssignmentEntity { // Qui enseigne quoi à quel groupe ?

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    private GroupEntity group;

    @ManyToOne
    private SubjectEntity subject;

    @ManyToOne
    private TeacherEntity teacher;
    @Enumerated(EnumType.STRING)
    private Period period;

}

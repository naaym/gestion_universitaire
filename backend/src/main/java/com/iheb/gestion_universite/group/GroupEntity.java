package com.iheb.gestion_universite.group;


import com.iheb.gestion_universite.acadmeic_level.AcademicLevelEntity;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "groups")
public class GroupEntity { // A B C
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String groupName;
    @ManyToOne
    @JoinColumn(name = "academic_level_id")
    private AcademicLevelEntity academicLevel;
}

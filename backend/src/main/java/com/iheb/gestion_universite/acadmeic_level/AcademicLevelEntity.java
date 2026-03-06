package com.iheb.gestion_universite.acadmeic_level;


import com.iheb.gestion_universite.speciality.SpecialityEntity;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
@Table(name = "academic_level")
public class AcademicLevelEntity { ///  1 2 3 4 5 MASTER1 MASTER2
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String academicName;
    private String  academicYear;
    @ManyToOne(fetch =  FetchType.EAGER)
    @JoinColumn(name = "speciality_id")
    private SpecialityEntity speciality;


}

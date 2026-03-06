package com.iheb.gestion_universite.speciality;

import com.iheb.gestion_universite.department.DepartmentEntity;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
@Table(name = "specialities")
public class SpecialityEntity { // GLSI SSIR SDIA
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String specialityName;

    @ManyToOne
    private DepartmentEntity department;

}

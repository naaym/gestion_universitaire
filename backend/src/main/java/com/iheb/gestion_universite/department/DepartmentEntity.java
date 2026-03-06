package com.iheb.gestion_universite.department;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.iheb.gestion_universite.speciality.SpecialityEntity;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.util.Set;

@Entity
@Getter
@Setter
@Table(name = "departments")
public class DepartmentEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(unique = true, nullable = false)
    private String departmentName;

@JsonIgnore
    @OneToMany(mappedBy = "department")
    private Set<SpecialityEntity> specialities;
}

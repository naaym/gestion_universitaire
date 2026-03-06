package com.iheb.gestion_universite.teaching_assignment.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class AssignTeacherRequest {
    private Long groupId;
    private Long subjectId;
    private String period;
}

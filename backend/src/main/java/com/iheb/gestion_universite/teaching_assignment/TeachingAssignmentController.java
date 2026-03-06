package com.iheb.gestion_universite.teaching_assignment;

import com.iheb.gestion_universite.teaching_assignment.dto.AssignTeacherRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/admin")
@RequiredArgsConstructor
public class TeachingAssignmentController {
    private final TeachingAssignmentService teachingAssignmentService;
    @PostMapping("/teachers/{teacherId}/assignments")
    public ResponseEntity<?> assignTeacherToGroup(@PathVariable Long teacherId, @RequestBody  AssignTeacherRequest request) {
        teachingAssignmentService.assignTeacher( teacherId, request);
        return  ResponseEntity.ok().build();
    }

}

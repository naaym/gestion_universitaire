package com.iheb.gestion_universite.acadmeic_level;

import com.iheb.gestion_universite.acadmeic_level.dto.AddAcademicLevelRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping ("/api/v1/admin")
public class AcademicLevelController {

    private final AcademicLevelService academicLevelService;

    @PostMapping ("/specialities/{specialityId}/academic-levels")
    public ResponseEntity<?> createAcademicLevel (@PathVariable Long specialityId, @RequestBody AddAcademicLevelRequest request) {

        academicLevelService.createAcademicLevel(specialityId, request);
        return ResponseEntity.ok()
                .build();
    }
    @PutMapping("/academic-levels/{id}")
    public ResponseEntity<?> updateAcademicLevel (@PathVariable Long id, @RequestBody AddAcademicLevelRequest request) {
        academicLevelService.updateAcademicLevel(id, request);
        return ResponseEntity.ok()
                .build();

}

}

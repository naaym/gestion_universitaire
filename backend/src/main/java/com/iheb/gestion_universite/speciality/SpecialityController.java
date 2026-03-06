package com.iheb.gestion_universite.speciality;

import com.iheb.gestion_universite.speciality.dto.AddSpecialityRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping ("/api/v1/admin/")
@RequiredArgsConstructor
public class SpecialityController {

    private final SpecialityService specialityService;

    @PostMapping ("/departments/{departmentId}/specialities")
    public ResponseEntity<?> addSpeciality (@PathVariable Long departmentId, @RequestBody AddSpecialityRequest request) {

        specialityService.addSpeciality(departmentId, request);
        return ResponseEntity.ok()
                .build();

    }
    @PutMapping(("/specialities/{specialityId}"))
    public ResponseEntity<?> updateSpeciality ( @PathVariable Long specialityId, @RequestBody AddSpecialityRequest request) {
    specialityService.updateSpeciality(specialityId, request);
    return ResponseEntity.ok()
            .build();
    }
    @PutMapping("/specialities/{specialityId}/department/{departmentId}")
    public ResponseEntity updateSpecialityDepartment (@PathVariable Long specialityId, @PathVariable Long departmentId) {
        specialityService.updateSpecialityDepartment(specialityId, departmentId);
        return ResponseEntity.ok()
                .build();
    }
}

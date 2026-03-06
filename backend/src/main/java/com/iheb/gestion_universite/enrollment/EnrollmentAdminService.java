package com.iheb.gestion_universite.enrollment;

import com.iheb.gestion_universite.enrollment.dto.ChangeEnrollmentStatusRequest;
import com.iheb.gestion_universite.enrollment.dto.EnrollStudentRequest;
import com.iheb.gestion_universite.group.GroupRepository;
import com.iheb.gestion_universite.student.StudentEntity;
import com.iheb.gestion_universite.student.StudentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;

@Service
@RequiredArgsConstructor
public class EnrollmentAdminService {

    private final GroupRepository groupRepository;

    private final StudentRepository studentRepository;

    private final EnrollmentRepo enrollmentRepo;

    public EnrollmentEntity enrollStudentToGroup (Long groupId, EnrollStudentRequest request) {
       ensureNoActiveEnrollment(request.studentId());

        EnrollmentEntity enrollment = createEnrollment(request.studentId(), groupId);
        return enrollmentRepo.save(enrollment);

    }

    public void changeEnrollmentStatus (Long id, String request) {
        EnrollmentEntity enrollment = enrollmentRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Enrollment not found"));
        enrollment.setStatus(EnrollmentStatus.valueOf(request.toUpperCase()));
        enrollmentRepo.save(enrollment);
    }

    private EnrollmentEntity createEnrollment (Long studentId, Long groupId) {

        StudentEntity student = studentRepository.findById(studentId)
                .orElseThrow(() -> new RuntimeException("Student) not found"));
        var group = groupRepository.findById(groupId)
                .orElseThrow(() -> new RuntimeException("Group not found"));
        EnrollmentEntity enrollment = new EnrollmentEntity();
        enrollment.setStudent(student);
        enrollment.setGroup(group);
        student.getEnrollments()
                .add(enrollment);
        enrollment.setEnrollmentDate(LocalDate.now());
        return enrollment;

    }
    private void ensureNoActiveEnrollment(Long studentId) {
        if (enrollmentRepo.existsByStudent_IdAndStatus(studentId, EnrollmentStatus.ACTIVE)) {
            throw new IllegalStateException("Student already has an ACTIVE enrollment");
        }
    }
}

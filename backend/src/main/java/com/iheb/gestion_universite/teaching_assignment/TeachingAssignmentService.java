package com.iheb.gestion_universite.teaching_assignment;


import com.iheb.gestion_universite.group.GroupRepository;
import com.iheb.gestion_universite.subject.SubjectRepository;
import com.iheb.gestion_universite.teacher.TeacherRepository;
import com.iheb.gestion_universite.teaching_assignment.dto.AssignTeacherRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class TeachingAssignmentService {

    private final TeacherRepository teacherRepository;

    private final GroupRepository groupRepository;
    private final TeachingAssignmentRepository teachingAssignmentRepository;
    private final SubjectRepository subjectRepository;

    public void assignTeacher(Long teacherId, AssignTeacherRequest request) {
        Period period ;
        try{
            period =Period.valueOf(request.getPeriod().toUpperCase());

        }catch (IllegalArgumentException e ){
            throw new RuntimeException("Invalid period value. Allowed values are: S1, S2, ALL");
        }
            if (isAssignmentExists(teacherId, request.getGroupId(), request.getSubjectId(), Period.valueOf(request.getPeriod()))) {
                throw new RuntimeException("This teaching assignment already exists");
            }
        var teacher = teacherRepository.findById(teacherId)
                .orElseThrow(() -> new RuntimeException("Teacher Not Found"));
        var group = groupRepository.findById(request.getGroupId())
                .orElseThrow(() -> new RuntimeException("Group Not Found"));
        var subject = subjectRepository.findById(request.getSubjectId()) .orElseThrow(() -> new RuntimeException("Subject Not Found"));
        var assignment = new TeachingAssignmentEntity();
        assignment.setTeacher(teacher);
        assignment.setGroup(group);
        assignment.setSubject(subject);
        assignment.setPeriod(period);
        teachingAssignmentRepository.save(assignment);
    }
    private boolean isAssignmentExists(Long teacherId, Long groupId, Long subjectId, Period period) {
        return teachingAssignmentRepository.existsByTeacherIdAndGroupIdAndSubjectIdAndPeriod(teacherId, groupId, subjectId, period);
    }
}

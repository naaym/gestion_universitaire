package com.iheb.gestion_universite.group;

import com.iheb.gestion_universite.acadmeic_level.AcademicLevelRepo;
import com.iheb.gestion_universite.group.dto.AddGroupRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor

public class GroupService {

    private final GroupRepository groupRepository;

    private final AcademicLevelRepo academicLevelRepo;

    public GroupEntity createGroup(Long academicLevelId, AddGroupRequest request) {
        checkIfGroupNameAndAcademicLevelIdExists(request.groupName(),  academicLevelId);
        var academicLevel = academicLevelRepo.findById(academicLevelId)
                .orElseThrow(() -> new RuntimeException("Academic level not found"));

        var group = GroupEntity.builder()
                .groupName(request.groupName())
                .academicLevel(academicLevel)
                .build();

        return groupRepository.save(group);
    }

    public void updateGroup (Long groupId, AddGroupRequest request) {
        checkIfGroupNameAndAcademicLevelIdExists(request.groupName(),  groupId);
        var group = groupRepository.findById(groupId)
                .orElseThrow(() -> new RuntimeException("Group not found"));

        group.setGroupName(request.groupName());

        groupRepository.save(group);

    }
    private void checkIfGroupNameAndAcademicLevelIdExists(String groupName, Long academicLevelId) {
        if (groupRepository.existsByGroupNameAndAcademicLevelId(groupName, academicLevelId)) {
            throw new RuntimeException("Group name already exists for the given academic level");
        }
    }
}

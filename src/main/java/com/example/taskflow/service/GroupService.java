package com.example.taskflow.service;

import com.example.taskflow.entity.Group;
import com.example.taskflow.entity.User;
import com.example.taskflow.repository.GroupRepository;
import com.example.taskflow.repository.UserRepository;

import org.springframework.stereotype.Service;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Service
public class GroupService {

    private final GroupRepository groupRepository;
    private final UserRepository userRepository;

    public GroupService(GroupRepository groupRepository,
                        UserRepository userRepository) {
        this.groupRepository = groupRepository;
        this.userRepository = userRepository;
    }

    // Create group
    public Group createGroup(String email, Group group) {

        User admin = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        group.setAdmin(admin);

        Set<User> members = new HashSet<>();
        members.add(admin);

        group.setMembers(members);

        return groupRepository.save(group);
    }

    // Add member to group
    public Group addMember(Long groupId, String memberEmail, String adminEmail) {

        Group group = groupRepository.findById(groupId)
                .orElseThrow(() -> new RuntimeException("Group not found"));

        if (!group.getAdmin().getEmail().equals(adminEmail)) {
            throw new RuntimeException("Only admin can add members");
        }

        User user = userRepository.findByEmail(memberEmail)
                .orElseThrow(() -> new RuntimeException("User not found"));

        group.getMembers().add(user);

        return groupRepository.save(group);
    }

    public List<Group> getMyGroups(String email) {

        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("User not found"));

        return groupRepository.findAll()
                .stream()
                .filter(group -> group.getMembers().contains(user))
                .toList();
    }
}
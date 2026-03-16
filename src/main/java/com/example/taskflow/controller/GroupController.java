package com.example.taskflow.controller;

import com.example.taskflow.entity.Group;
import com.example.taskflow.entity.User;
import com.example.taskflow.repository.GroupRepository;
import com.example.taskflow.repository.UserRepository;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/groups")
public class GroupController {

    private final GroupRepository groupRepository;
    private final UserRepository userRepository;

    public GroupController(GroupRepository groupRepository,
                           UserRepository userRepository) {
        this.groupRepository = groupRepository;
        this.userRepository = userRepository;
    }

    @PreAuthorize("hasRole('ADMIN')")
    @PostMapping("/{groupId}/add/{userId}")
    public String addUserToGroup(@PathVariable Long groupId,
                                 @PathVariable Long userId) {

        Group group = groupRepository.findById(groupId)
                .orElseThrow(() -> new RuntimeException("Group not found"));

        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));

        group.getMembers().add(user);

        groupRepository.save(group);

        return "User added to group successfully";
    }
}
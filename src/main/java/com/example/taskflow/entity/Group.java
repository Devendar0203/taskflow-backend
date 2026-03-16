package com.example.taskflow.entity;

import jakarta.persistence.*;
import java.util.HashSet;
import java.util.Set;

@Entity
@Table(name = "groups")
public class Group {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    // Admin who created the group
    @ManyToOne
    @JoinColumn(name = "admin_id")
    private User admin;

    // Users inside the group
    @ManyToMany
    @JoinTable(
            name = "group_users",
            joinColumns = @JoinColumn(name = "group_id"),
            inverseJoinColumns = @JoinColumn(name = "user_id")
    )
    private Set<User> members = new HashSet<>();


    // ===== CONSTRUCTORS =====

    public Group() {}

    public Group(Long id, String name, User admin, Set<User> members) {
        this.id = id;
        this.name = name;
        this.admin = admin;
        this.members = members;
    }

    // ===== GETTERS & SETTERS =====

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public User getAdmin() {
        return admin;
    }

    public Set<User> getMembers() {
        return members;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setAdmin(User admin) {
        this.admin = admin;
    }

    public void setMembers(Set<User> members) {
        this.members = members;
    }
}
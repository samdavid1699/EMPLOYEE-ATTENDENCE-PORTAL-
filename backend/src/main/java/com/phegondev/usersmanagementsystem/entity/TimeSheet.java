package com.phegondev.usersmanagementsystem.entity;

import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
public class TimeSheet {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private LocalDate date;

    @ManyToOne
    @JoinColumn(name = "user_id", referencedColumnName = "id")
    @JoinColumn(name = "user_name", referencedColumnName = "name")
    @JsonBackReference
    private OurUsers ourUsers;

    public TimeSheet() {}

    public TimeSheet(Long id, LocalDate date) {
        this.id = id;
        this.date = date;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public LocalDate getDate() {
        return date;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }

    public OurUsers getOurUsers() {
        return ourUsers;
    }

    public void setOurUsers(OurUsers ourUsers) {
        this.ourUsers = ourUsers;
    }

    // Additional methods to get userId and userName
    public Long getUserId() {
        return (ourUsers != null) ? ourUsers.getId() : null;
    }

    public String getUserName() {
        return (ourUsers != null) ? ourUsers.getName() : null;
    }
}

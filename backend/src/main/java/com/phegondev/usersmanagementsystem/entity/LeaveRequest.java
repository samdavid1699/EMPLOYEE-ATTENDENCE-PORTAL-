package com.phegondev.usersmanagementsystem.entity;

import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;
import java.sql.Date;

@Entity
@Table(name = "leave_requests")
public class LeaveRequest {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;

    private Date startDate;

    private Date endDate;

    private String leaveType;

    private String reason;

    private Date createdAt = new Date(System.currentTimeMillis());

    private String status = "PENDING";  // Default status is PENDING

    public LeaveRequest(Long id, Date startDate, Date endDate, String leaveType, String reason, Date createdAt, String status) {
        this.id = id;
        this.startDate = startDate;
        this.endDate = endDate;
        this.leaveType = leaveType;
        this.reason = reason;
        this.createdAt = createdAt;
        this.status = status;
    }
    public LeaveRequest(){}


    @ManyToOne
    @JoinColumn(name = "user_id", referencedColumnName = "id")
    @JoinColumn(name = "user_name", referencedColumnName = "name")
    @JsonBackReference
    private OurUsers ourUsers;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Date getStartDate() {
        return startDate;
    }

    public void setStartDate(Date startDate) {
        this.startDate = startDate;
    }

    public Date getEndDate() {
        return endDate;
    }

    public void setEndDate(Date endDate) {
        this.endDate = endDate;
    }

    public String getLeaveType() {
        return leaveType;
    }

    public void setLeaveType(String leaveType) {
        this.leaveType = leaveType;
    }

    public String getReason() {
        return reason;
    }

    public void setReason(String reason) {
        this.reason = reason;
    }

    public Date getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(Date createdAt) {
        this.createdAt = createdAt;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }


//Adding the User Column to this
    public Long getUserId() {
        return (ourUsers != null) ? ourUsers.getId() : null;
    }

    public String getUserName() {
        return (ourUsers != null) ? ourUsers.getName() : null;
    }
}

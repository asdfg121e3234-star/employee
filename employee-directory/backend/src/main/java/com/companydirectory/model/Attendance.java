package com.companydirectory.model;

import jakarta.persistence.*;
import java.time.LocalDate;
import java.time.LocalTime;

@Entity
@Table(name = "attendance")
public class Attendance {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "employee_id")
    private Employee employee;

    private LocalDate date;

    @Enumerated(EnumType.STRING)
    private Status status = Status.PRESENT;

    private LocalTime checkIn;
    private LocalTime checkOut;

    public enum Status { PRESENT, ABSENT, REMOTE }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public Employee getEmployee() { return employee; }
    public void setEmployee(Employee employee) { this.employee = employee; }
    public java.time.LocalDate getDate() { return date; }
    public void setDate(java.time.LocalDate date) { this.date = date; }
    public Status getStatus() { return status; }
    public void setStatus(Status status) { this.status = status; }
    public java.time.LocalTime getCheckIn() { return checkIn; }
    public void setCheckIn(java.time.LocalTime checkIn) { this.checkIn = checkIn; }
    public java.time.LocalTime getCheckOut() { return checkOut; }
    public void setCheckOut(java.time.LocalTime checkOut) { this.checkOut = checkOut; }
}

package com.companydirectory.service;

import com.companydirectory.model.Attendance;
import com.companydirectory.model.Employee;
import com.companydirectory.repository.AttendanceRepository;
import com.companydirectory.repository.EmployeeRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalTime;

@Service
public class AttendanceService {
    private final AttendanceRepository attendanceRepository;
    private final EmployeeRepository employeeRepository;

    public AttendanceService(AttendanceRepository attendanceRepository, EmployeeRepository employeeRepository) {
        this.attendanceRepository = attendanceRepository;
        this.employeeRepository = employeeRepository;
    }

    public Attendance checkIn(Long employeeId) {
        Employee e = employeeRepository.findById(employeeId).orElseThrow();
        LocalDate today = LocalDate.now();
        Attendance a = attendanceRepository.findByEmployeeIdAndDate(employeeId, today).orElseGet(() -> {
            Attendance na = new Attendance(); na.setEmployee(e); na.setDate(today); return na; });
        a.setCheckIn(LocalTime.now());
        a.setStatus(Attendance.Status.PRESENT);
        return attendanceRepository.save(a);
    }

    public Attendance checkOut(Long employeeId) {
        LocalDate today = LocalDate.now();
        Attendance a = attendanceRepository.findByEmployeeIdAndDate(employeeId, today).orElseThrow();
        a.setCheckOut(LocalTime.now());
        return attendanceRepository.save(a);
    }
}

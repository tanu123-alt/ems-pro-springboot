package com.ems.controller;

import com.ems.model.Attendance;
import com.ems.service.AttendanceService;
import com.ems.service.EmployeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.time.LocalTime;

@Controller
@RequestMapping("/attendance")
public class AttendanceController {

    @Autowired
    private AttendanceService attendanceService;

    @Autowired
    private EmployeeService employeeService;

    @GetMapping
    public String viewAttendance(Model model) {
        model.addAttribute("attendances", attendanceService.getAllAttendance());
        return "attendance";
    }

    @GetMapping("/clock-in/{employeeId}")
    public String clockIn(@PathVariable("employeeId") Long employeeId) {
        Attendance attendance = new Attendance();
        attendance.setEmployee(employeeService.getEmployeeById(employeeId));
        attendance.setDate(LocalDate.now());
        attendance.setClockInTime(LocalTime.now());
        attendance.setStatus("Present");
        attendanceService.saveAttendance(attendance);
        return "redirect:/attendance";
    }

    @GetMapping("/clock-out/{id}")
    public String clockOut(@PathVariable("id") Long id) {
        attendanceService.clockOut(id);
        return "redirect:/attendance";
    }
}

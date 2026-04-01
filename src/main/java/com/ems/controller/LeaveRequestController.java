package com.ems.controller;

import com.ems.model.LeaveRequest;
import com.ems.service.LeaveRequestService;
import com.ems.service.EmployeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;

@Controller
@RequestMapping("/leaves")
public class LeaveRequestController {

    @Autowired
    private LeaveRequestService leaveRequestService;

    @Autowired
    private EmployeeService employeeService;

    @GetMapping
    public String viewLeaves(Model model) {
        model.addAttribute("leaves", leaveRequestService.getAllLeaveRequests());
        return "leaves";
    }

    @GetMapping("/new/{employeeId}")
    public String showNewLeaveForm(@PathVariable("employeeId") Long employeeId, Model model) {
        LeaveRequest leaveRequest = new LeaveRequest();
        leaveRequest.setEmployee(employeeService.getEmployeeById(employeeId));
        model.addAttribute("leaveRequest", leaveRequest);
        return "new_leave";
    }

    @PostMapping("/save")
    public String saveLeave(@ModelAttribute("leaveRequest") LeaveRequest request) {
        leaveRequestService.saveLeaveRequest(request);
        return "redirect:/leaves";
    }

    @GetMapping("/approve/{id}")
    public String approveLeave(@PathVariable("id") Long id) {
        leaveRequestService.updateLeaveStatus(id, "Approved");
        return "redirect:/leaves";
    }

    @GetMapping("/reject/{id}")
    public String rejectLeave(@PathVariable("id") Long id) {
        leaveRequestService.updateLeaveStatus(id, "Rejected");
        return "redirect:/leaves";
    }
}

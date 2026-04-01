package com.ems.service;

import com.ems.model.LeaveRequest;
import com.ems.repository.LeaveRequestRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class LeaveRequestService {

    @Autowired
    private LeaveRequestRepository leaveRequestRepository;

    public List<LeaveRequest> getAllLeaveRequests() {
        return leaveRequestRepository.findAll();
    }

    public List<LeaveRequest> getLeaveRequestsByEmployeeId(Long employeeId) {
        return leaveRequestRepository.findByEmployeeId(employeeId);
    }

    public void saveLeaveRequest(LeaveRequest request) {
        if (request.getStatus() == null) {
            request.setStatus("Pending");
        }
        leaveRequestRepository.save(request);
    }

    public void updateLeaveStatus(Long id, String status) {
        Optional<LeaveRequest> optional = leaveRequestRepository.findById(id);
        if (optional.isPresent()) {
            LeaveRequest request = optional.get();
            request.setStatus(status);
            leaveRequestRepository.save(request);
        }
    }

    public void deleteLeaveRequestById(Long id) {
        leaveRequestRepository.deleteById(id);
    }
}

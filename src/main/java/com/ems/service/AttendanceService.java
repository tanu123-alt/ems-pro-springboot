package com.ems.service;

import com.ems.model.Attendance;
import com.ems.repository.AttendanceRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.List;
import java.util.Optional;

@Service
public class AttendanceService {

    @Autowired
    private AttendanceRepository attendanceRepository;

    public List<Attendance> getAllAttendance() {
        return attendanceRepository.findAll();
    }

    public List<Attendance> getAttendanceByEmployeeId(Long employeeId) {
        return attendanceRepository.findByEmployeeId(employeeId);
    }

    public void saveAttendance(Attendance attendance) {
        attendanceRepository.save(attendance);
    }

    public void clockOut(Long id) {
        Optional<Attendance> optional = attendanceRepository.findById(id);
        if (optional.isPresent()) {
            Attendance attendance = optional.get();
            attendance.setClockOutTime(LocalTime.now());
            attendanceRepository.save(attendance);
        }
    }

    public void deleteAttendanceById(Long id) {
        attendanceRepository.deleteById(id);
    }
}

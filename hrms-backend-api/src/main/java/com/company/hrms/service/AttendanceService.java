package com.company.hrms.service;

import com.company.hrms.model.Attendance;
import com.company.hrms.repository.AttendanceRepository;
import com.company.hrms.dto.AttendanceDTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class AttendanceService {

    @Autowired
    private AttendanceRepository attendanceRepository;

    public AttendanceDTO clockIn(AttendanceDTO attendanceDTO) {
        Attendance attendance = new Attendance();
        attendance.setEmployeeId(attendanceDTO.getEmployeeId());
        attendance.setClockInTime(attendanceDTO.getClockInTime());
        attendanceRepository.save(attendance);
        return attendanceDTO;
    }

    public AttendanceDTO clockOut(Long attendanceId, AttendanceDTO attendanceDTO) {
        Optional<Attendance> attendanceOptional = attendanceRepository.findById(attendanceId);
        if (attendanceOptional.isPresent()) {
            Attendance attendance = attendanceOptional.get();
            attendance.setClockOutTime(attendanceDTO.getClockOutTime());
            attendanceRepository.save(attendance);
            return attendanceDTO;
        }
        throw new ResourceNotFoundException("Attendance record not found");
    }

    public List<Attendance> getAttendanceRecords(Long employeeId) {
        return attendanceRepository.findByEmployeeId(employeeId);
    }
}
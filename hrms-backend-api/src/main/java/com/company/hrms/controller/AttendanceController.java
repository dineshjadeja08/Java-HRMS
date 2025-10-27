package com.company.hrms.controller;

import com.company.hrms.dto.AttendanceDTO;
import com.company.hrms.service.AttendanceService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/attendance")
public class AttendanceController {

    @Autowired
    private AttendanceService attendanceService;

    @PostMapping("/clock-in")
    public ResponseEntity<AttendanceDTO> clockIn(@RequestBody AttendanceDTO attendanceDTO) {
        AttendanceDTO createdAttendance = attendanceService.clockIn(attendanceDTO);
        return ResponseEntity.ok(createdAttendance);
    }

    @PostMapping("/clock-out")
    public ResponseEntity<AttendanceDTO> clockOut(@RequestBody AttendanceDTO attendanceDTO) {
        AttendanceDTO updatedAttendance = attendanceService.clockOut(attendanceDTO);
        return ResponseEntity.ok(updatedAttendance);
    }

    @GetMapping("/{employeeId}")
    public ResponseEntity<List<AttendanceDTO>> getAttendanceRecords(@PathVariable Long employeeId) {
        List<AttendanceDTO> attendanceRecords = attendanceService.getAttendanceRecords(employeeId);
        return ResponseEntity.ok(attendanceRecords);
    }
}
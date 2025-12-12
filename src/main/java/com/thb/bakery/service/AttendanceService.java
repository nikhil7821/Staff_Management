package com.thb.bakery.service;

import com.thb.bakery.dto.request.AttendanceRequest;
import com.thb.bakery.dto.response.AttendanceResponse;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;

public interface AttendanceService {

    // Mark attendance (check-in/check-out)
    AttendanceResponse markAttendance(AttendanceRequest request);

    // Bulk mark attendance
    List<AttendanceResponse> bulkMarkAttendance(List<AttendanceRequest> requests);

    // Update existing attendance
    AttendanceResponse updateAttendance(Long attendanceId, AttendanceRequest request);

    // Get attendance by staff and date range
    List<AttendanceResponse> getAttendanceByStaffAndDateRange(Long staffId, LocalDate startDate, LocalDate endDate);

    // Get all attendance for a specific date
    List<AttendanceResponse> getAttendanceByDate(LocalDate date);

    // Get today's attendance for a staff
    AttendanceResponse getTodayAttendance(Long staffId);

    // Check if staff has attendance for today
    boolean hasAttendanceForToday(Long staffId);

    // Get monthly attendance summary
    Map<String, Object> getAttendanceSummary(Long staffId, String monthStr);

    // Get monthly attendance data
    List<AttendanceResponse> getMonthlyAttendance(Long staffId, LocalDate month);
}

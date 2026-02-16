package com.example.stockinventorysystem.controller;

import java.io.IOException;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Base64;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import com.example.stockinventorysystem.dto.AttendanceRequest;
import com.example.stockinventorysystem.dto.AttendanceResponse;
import com.example.stockinventorysystem.dto.MessageResponse;
import com.example.stockinventorysystem.model.AdvancePayment;
import com.example.stockinventorysystem.model.Attendance;
import com.example.stockinventorysystem.model.EAttendanceStatus;
import com.example.stockinventorysystem.model.Employee;
import com.example.stockinventorysystem.model.Role;
import com.example.stockinventorysystem.repository.AdvancePaymentRepository;
import com.example.stockinventorysystem.repository.AttendanceRepository;
import com.example.stockinventorysystem.repository.EmployeeRepository;
import com.example.stockinventorysystem.repository.RoleRepository;
import com.example.stockinventorysystem.service.PhotoStorageService;

import jakarta.validation.Valid;

@CrossOrigin(origins = "*", maxAge = 3600)
@RestController
@RequestMapping("/api/attendance")
public class AttendanceController {

    @Autowired
    AttendanceRepository attendanceRepository;
    @Autowired
    private RoleRepository roleRepository;
    
    @Autowired
    private AdvancePaymentRepository advanceRepo;

    @Autowired
    private EmployeeRepository employeeRepository;
    
    @Autowired
    private PhotoStorageService photoStorageService;

    @GetMapping
   // @PreAuthorize("hasRole('USER') or hasRole('MODERATOR') or hasRole('ADMIN')")
    public ResponseEntity<List<AttendanceResponse>> getAllAttendance() {
        List<Attendance> attendance = attendanceRepository.findAll();
        List<AttendanceResponse> responses = attendance.stream()
        		.sorted(Comparator.comparing(
                        Attendance::getAttendanceDate,
                        Comparator.nullsLast(Comparator.reverseOrder())
                ))
                .map(this::convertToAttendanceResponse)
                .collect(Collectors.toList());
        return ResponseEntity.ok(responses);
    }

    @GetMapping("/{id}")
    @PreAuthorize("hasRole('USER') or hasRole('MODERATOR') or hasRole('ADMIN')")
    public ResponseEntity<?> getAttendanceById(@PathVariable Long id) {
        return attendanceRepository.findById(id)
                .map(attendance -> ResponseEntity.ok(convertToAttendanceResponse(attendance)))
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/employee/{empId}")
    @PreAuthorize("hasRole('USER') or hasRole('MODERATOR') or hasRole('ADMIN')")
    public ResponseEntity<List<AttendanceResponse>> getAttendanceByEmployee(@PathVariable String empId) {
        List<Attendance> attendance = attendanceRepository.findByEmpId(empId);
        List<AttendanceResponse> responses = attendance.stream()
                .map(this::convertToAttendanceResponse)
                .collect(Collectors.toList());
        return ResponseEntity.ok(responses);
    }

    @GetMapping("/status/{status}")
    @PreAuthorize("hasRole('USER') or hasRole('MODERATOR') or hasRole('ADMIN')")
    public ResponseEntity<List<AttendanceResponse>> getAttendanceByStatus(@PathVariable EAttendanceStatus status) {
        List<Attendance> attendance = attendanceRepository.findByStatus(status);
        List<AttendanceResponse> responses = attendance.stream()
                .map(this::convertToAttendanceResponse)
                .collect(Collectors.toList());
        return ResponseEntity.ok(responses);
    }

    @GetMapping("/date-range")
    @PreAuthorize("hasRole('USER') or hasRole('MODERATOR') or hasRole('ADMIN')")
    public ResponseEntity<List<AttendanceResponse>> getAttendanceByDateRange(
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate startDate,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate endDate) {
        List<Attendance> attendance = attendanceRepository.findByAttendanceDateBetween(startDate, endDate);
        List<AttendanceResponse> responses = attendance.stream()
                .map(this::convertToAttendanceResponse)
                .collect(Collectors.toList());
        return ResponseEntity.ok(responses);
    }

    @PostMapping
   // @PreAuthorize("hasRole('MODERATOR') or hasRole('ADMIN')")
    public ResponseEntity<?> createAttendance(@Valid @RequestBody AttendanceRequest attendanceRequest) {
        if (attendanceRepository.existsByEmpIdAndAttendanceDate(
                attendanceRequest.getEmpId(), attendanceRequest.getAttendanceDate())) {
            return ResponseEntity
                    .badRequest()
                    .body(new MessageResponse("Error: Attendance already exists for this employee on this date!"));
        }
       
	  	  Optional<Employee> empOptional = employeeRepository.findByEmployeeNameOrEmployeeId(attendanceRequest.getEmpName(),attendanceRequest.getEmpId());
	  	 if(empOptional.isEmpty()) {
	  		  return ResponseEntity
	                    .badRequest()
	                    .body(new MessageResponse("Error: Employee Does Not Exists. "));
	  	  }
	  	 Optional<Role> roleOptional = Optional.empty();
	  	 if(empOptional.get().getRoleId() != null) {
	  		roleOptional = roleRepository.findById(empOptional.get().getRoleId());
	  	 }
        Attendance attendance = new Attendance();
        attendance.setEmpId(empOptional.get().getId().toString());
        attendance.setFirstName(empOptional.get().getFirstName());
        attendance.setLastName(empOptional.get().getLastName());
        attendance.setRole(roleOptional.get().getRoleCode());
        attendance.setAttendanceDate(attendanceRequest.getAttendanceDate());
        attendance.setTimeIn(attendanceRequest.getTimeIn());
        attendance.setTimeOut(attendanceRequest.getTimeOut());
        attendance.setStatus(attendanceRequest.getStatus());
        attendance.setAdvance(attendanceRequest.getAdvance());
        attendance.setComments(attendanceRequest.getComments());
        attendance.setLocation(attendanceRequest.getLocation());
        attendanceRepository.save(attendance);
        
        return ResponseEntity.status(HttpStatus.CREATED).body(attendance);
    }

    @PutMapping("/{id}")
  //  @PreAuthorize("hasRole('MODERATOR') or hasRole('ADMIN')")
    public ResponseEntity<?> updateAttendance(@PathVariable Long id,
                                            @Valid @RequestBody AttendanceRequest attendanceRequest) {
        return attendanceRepository.findById(id)
                .map(attendance -> {
                	if(attendanceRequest.getEmpId() != null) {
                        attendance.setEmpId(attendanceRequest.getEmpId());
                	}
                	if(attendanceRequest.getFirstName() != null) {
                        attendance.setFirstName(attendanceRequest.getFirstName());	
                	}
                	if(attendanceRequest.getLastName() != null)
                    attendance.setLastName(attendanceRequest.getLastName());
                	if(attendanceRequest.getRole() != null)
                    attendance.setRole(attendanceRequest.getRole());
                	if(attendanceRequest.getAttendanceDate() != null)
                    attendance.setAttendanceDate(attendanceRequest.getAttendanceDate());
                	if(attendanceRequest.getTimeIn() != null)
                    attendance.setTimeIn(attendanceRequest.getTimeIn());
                	if(attendanceRequest.getTimeOut() != null)
                    attendance.setTimeOut(attendanceRequest.getTimeOut());
                	if(attendanceRequest.getStatus() != null)
                    attendance.setStatus(attendanceRequest.getStatus());
                	if(attendanceRequest.getComments() != null)
                    attendance.setComments(attendanceRequest.getComments());
                	if(attendanceRequest.getLocation() != null)
                        attendance.setLocation(attendanceRequest.getLocation());
                    attendanceRepository.save(attendance);
                    return ResponseEntity.ok(convertToAttendanceResponse(attendance));
                })
                .orElse(ResponseEntity.notFound().build());
    }

    @PatchMapping("/{id}/status")
    @PreAuthorize("hasRole('MODERATOR') or hasRole('ADMIN')")
    public ResponseEntity<?> updateAttendanceStatus(@PathVariable Long id,
                                                  @RequestParam EAttendanceStatus status) {
        return attendanceRepository.findById(id)
                .map(attendance -> {
                    attendance.setStatus(status);
                    attendanceRepository.save(attendance);
                    return ResponseEntity.ok(convertToAttendanceResponse(attendance));
                })
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    //@PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<?> deleteAttendance(@PathVariable Long id) {
        return attendanceRepository.findById(id)
                .map(attendance -> {
                    attendanceRepository.delete(attendance);
                    return ResponseEntity.ok(new MessageResponse("Attendance record deleted successfully"));
                })
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping("/{id}/photo")
    @PreAuthorize("hasRole('MODERATOR') or hasRole('ADMIN')")
    public ResponseEntity<?> uploadAttendancePhoto(
            @PathVariable Long id,
            @RequestParam("photo") MultipartFile photo) {
        try {
            return attendanceRepository.findById(id)
                    .map(attendance -> {
                        try {
                            // Process and store the photo with timestamp
                            LocalDateTime now = LocalDateTime.now();
                            byte[] photoData = photoStorageService.processAndStorePhoto(photo, now);
                            
                            // Update the attendance record
                            attendance.setPhotoData(photoData);
                            attendance.setPhotoTimestamp(now);
                            
                            attendanceRepository.save(attendance);
                            
                            return ResponseEntity.ok(convertToAttendanceResponse(attendance));
                        } catch (IOException e) {
                            return ResponseEntity
                                    .status(HttpStatus.INTERNAL_SERVER_ERROR)
                                    .body(new MessageResponse("Error processing photo: " + e.getMessage()));
                        }
                    })
                    .orElse(ResponseEntity.notFound().build());
        } catch (IllegalArgumentException e) {
            return ResponseEntity
                    .badRequest()
                    .body(new MessageResponse("Error: " + e.getMessage()));
        }
    }

    private AttendanceResponse convertToAttendanceResponse(Attendance attendance) {
        Optional<Employee> getOptionalEmOptional = employeeRepository.findById(Long.valueOf(attendance.getEmpId()));
        AttendanceResponse response = new AttendanceResponse();
        response.setId(attendance.getId());
        if(getOptionalEmOptional.get().getEmployeeId() != null) {
            response.setEmployeeId(getOptionalEmOptional.get().getEmployeeId());
        }
        response.setEmpId(attendance.getEmpId());
        response.setFirstName(attendance.getFirstName());
        response.setLastName(attendance.getLastName());
        response.setRole(attendance.getRole());
        response.setAttendanceDate(attendance.getAttendanceDate());
        response.setTimeIn(attendance.getTimeIn());
        response.setTimeOut(attendance.getTimeOut());
        response.setStatus(attendance.getStatus());
        response.setAdvance(attendance.getAdvance());
        response.setComments(attendance.getComments());
        response.setLocation(attendance.getLocation());
        // Include photo data if available
        if (attendance.getPhotoData() != null) {
            response.setPhotoBase64(Base64.getEncoder().encodeToString(attendance.getPhotoData()));
            response.setPhotoTimestamp(attendance.getPhotoTimestamp());
        }
        
        return response;
    }
    
  

   
}

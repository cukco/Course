package com.example.Course.Controller;

import com.example.Course.API.APIResponse;
import com.example.Course.DTO.EnrollmentCreateRequest;
import com.example.Course.DTO.EnrollmentResponse;
import com.example.Course.Models.Student;
import com.example.Course.Models.StudentEnrollment;
import com.example.Course.Service.StudentEnrollmentService;
import com.example.Course.Service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequestMapping("/courses/{courseId}")
public class EnrollmentController {
    private final StudentEnrollmentService studentEnrollmentService;

    @Autowired
    public EnrollmentController(StudentEnrollmentService studentEnrollmentService) {
        this.studentEnrollmentService = studentEnrollmentService;
    }

    @PostMapping("/enrollments")
    public ResponseEntity<APIResponse<EnrollmentResponse>> enrollStudent(@PathVariable int courseId, @RequestBody EnrollmentCreateRequest req){
        try{
            StudentEnrollment studentEnrollment = studentEnrollmentService.enrollStudent(courseId, req.getStudentID());
            EnrollmentResponse enrollmentResponse=new EnrollmentResponse(req.getStudentID(),courseId,studentEnrollment.getCreatedAt());
            return ResponseEntity.ok(new APIResponse<>(true,"Student Successfully Enrolled",enrollmentResponse));
        }catch(Exception e){
            return ResponseEntity.status(400).body(new APIResponse<>(false,e.getMessage(),null));
        }
    }

    @DeleteMapping("/enrollments/students/{studentID}")
    public ResponseEntity<APIResponse<Object>> dropout(@PathVariable int courseId, @PathVariable int studentID) {
        try {
            studentEnrollmentService.dropout(studentID, courseId);
            return ResponseEntity.ok(new APIResponse<>(true, "Student successfully dropped out", null));
        } catch (Exception e) {
            return ResponseEntity.status(204).body(new APIResponse<>(false, e.getMessage(), null));
        }
    }

    @GetMapping("/enrollments/students")
    public ResponseEntity<APIResponse<List<StudentEnrollment>>> findByName(@RequestParam(value = "search",required=false) String search) {
        try{
            List<StudentEnrollment> studentEnrollments = studentEnrollmentService.findByName(search);
            return ResponseEntity.ok(new APIResponse<>(true, "Search successful", studentEnrollments));
        }catch(Exception e){
            return ResponseEntity.status(204).body(new APIResponse<>(false, e.getMessage(), null));
        }

    }
}

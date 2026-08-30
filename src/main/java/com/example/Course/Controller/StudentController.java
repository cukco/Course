package com.example.Course.Controller;

import com.example.Course.API.APIResponse;
import com.example.Course.DTO.StudentCreateRequest;
import com.example.Course.Models.Student;
import com.example.Course.Service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/students")
public class StudentController {

    private final StudentService studentService;

    @Autowired
    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }

    @PostMapping
    public ResponseEntity<APIResponse<StudentCreateRequest>> addStudent(@RequestBody StudentCreateRequest req){
        try{
            Student student =studentService.create(req);
            return ResponseEntity.ok(new APIResponse<>(true,"Student Created Sucessfully",req));
        }catch(Exception e){
            return ResponseEntity.status(400).body(new APIResponse<>(false,e.getMessage(),null));
        }
    }

}

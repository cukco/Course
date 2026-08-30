package com.example.Course.Controller;

import com.example.Course.API.APIResponse;
import com.example.Course.DTO.*;
import com.example.Course.Models.Course;
import com.example.Course.Models.CourseStatus;
import com.example.Course.Service.CourseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Sort;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/courses")
public class CourseController {
    private final CourseService courseService;

    @Autowired
    public CourseController(CourseService courseService) {
        this.courseService = courseService;
    }

    @PostMapping
    public ResponseEntity<APIResponse<Course>> saveCourse(@RequestBody CourseCreateRequest req) {
        try{
            Course course=courseService.createCourse(req);
            return ResponseEntity.ok(new APIResponse<>(true, "Course Created Successfully", course));
        }catch(Exception e){
            return ResponseEntity.status(400).body(new APIResponse<>(false,e.getMessage(),null));
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<APIResponse<Course>> updateCourse(@PathVariable int id, @RequestBody CourseUpdateRequest req) {
        try{
            Course course=courseService.updateCourse(id, req);
            return ResponseEntity.ok(new APIResponse<>(true, "Course Updated Successfully", course));
        }catch(Exception e){
            return ResponseEntity.status(400).body(new APIResponse<>(false,e.getMessage(),null));
        }
    }


    @GetMapping
    public ResponseEntity<APIResponse<PageResponse<CourseResponseV2>>> findByStatus(@RequestParam(defaultValue = "0") int page,
                                                                                    @RequestParam(defaultValue = "10") int size,
                                                                                    String sortBy,
                                                                                    String direction,
                                                                                    CourseStatus status,
                                                                                    String title) {
        try{
            PageResponse<CourseResponseV2> courseResponses=courseService.getPagedCoursesV2(page, size, sortBy, direction,status,title);
            return ResponseEntity.ok(new APIResponse<>(true, "Success", courseResponses));
        }catch(Exception e){
            return ResponseEntity.status(400).body(new APIResponse<>(false,e.getMessage(),null));
        }
    }

}

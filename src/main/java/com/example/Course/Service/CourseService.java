package com.example.Course.Service;

import com.example.Course.DTO.*;
import com.example.Course.Models.Course;
import com.example.Course.Models.CourseStatus;
import com.example.Course.Models.Instructor;
import com.example.Course.Repositories.CourseRepository;
import com.example.Course.Repositories.InstructorRepository;
import org.springframework.data.domain.Page;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CourseService {
    @Autowired
    private CourseRepository courseRepository;

    @Autowired
    private InstructorRepository instructorRepository;

    public CourseService(CourseRepository courseRepository) {
        this.courseRepository = courseRepository;
    }

    public Course findCourseByID(int id){
        return courseRepository.findById(id).orElseThrow(()->new RuntimeException("Course not found"));
    }

    public List<CourseResponse> findAll(){

        return courseRepository.findAll().stream().map(course -> new CourseResponse(
                course.getId(),
                course.getTitle(),
                course.getStatus(),
                new CourseInstructorResponse(
                        course.getInstructor().getId(),
                        course.getInstructor().getName()
                ))
        ).toList();
    }

    public Course createCourse(CourseCreateRequest req){
        Instructor instructor=instructorRepository.findById(req.getInstructorId()).
                orElseThrow(()->new RuntimeException("Instructor not found"));
        Course course=new Course();
        course.setStatus(req.getStatus());
        course.setTitle(req.getTitle());
        course.setInstructor(instructor);
        return courseRepository.save(course);
    }

    public Course updateCourse(int id, CourseUpdateRequest req){
        Course course=findCourseByID(id);
        course.setTitle(req.getTitle());
        course.setStatus(req.getStatus());
        return courseRepository.save(course);
    }

    public PageResponse<CourseResponse> getPagedCourses(int page, int size, String sortBy, Sort.Direction direction){
        if(page<0) page=0;
        if(sortBy==null || sortBy.trim().equals("")){ sortBy="id";}

        Pageable pageable = PageRequest.of(page, size, direction, sortBy);

        Page<Course> coursePage=courseRepository.findAll(pageable);

        Page<CourseResponse> page1= coursePage.map(course -> {
            CourseResponse courseResponse= new CourseResponse(course.getId(),
                    course.getTitle(),
                    course.getStatus(),
                    new CourseInstructorResponse(
                            course.getInstructor().getId(),
                            course.getInstructor().getName()
                    ));
            return  courseResponse;
        });

        PageResponse<CourseResponse> pageResponse= new PageResponse<>();

        pageResponse.setPage(page1.getTotalPages());
        pageResponse.setSize(page1.getSize());
        pageResponse.setItems(page1.getContent());
        pageResponse.setTotalPages(page1.getTotalPages());
        pageResponse.setTotalItems(page1.getTotalElements());
        pageResponse.setLast(page1.isLast());

        return pageResponse;
    }

    public PageResponse<CourseResponse> getPagedCoursesByStatus(int page, int size, String sortBy,
                                                                Sort.Direction direction,
                                                                CourseStatus status){
        if(page<0) page=0;
        if(sortBy==null || sortBy.trim().equals("")){ sortBy="id";}

        Pageable pageable = PageRequest.of(page, size, direction, sortBy);
        Page<Course> coursePage=courseRepository.findByStatus(status,pageable);

        Page<CourseResponse> page1= coursePage.map(course -> {
            CourseResponse courseResponse= new CourseResponse(course.getId(),
                    course.getTitle(),
                    course.getStatus(),
                    new CourseInstructorResponse(
                            course.getInstructor().getId(),
                            course.getInstructor().getName()
                    ));
            return  courseResponse;
        });

        PageResponse<CourseResponse> pageResponse= new PageResponse<>();

        pageResponse.setPage(page1.getTotalPages());
        pageResponse.setSize(page1.getSize());
        pageResponse.setItems(page1.getContent());
        pageResponse.setTotalPages(page1.getTotalPages());
        pageResponse.setTotalItems(page1.getTotalElements());
        pageResponse.setLast(page1.isLast());

        return pageResponse;

    }

    public PageResponse<CourseResponseV2> getPagedCoursesV2(int page,
                                                            int size,
                                                            String sortBy,
                                                            String direction,
                                                            CourseStatus status,
                                                            String title){
        if(page<0) page=0;
        if(sortBy==null || sortBy.trim().equals("")){ sortBy="id";}

        Sort sort;

        if(direction==null ||  direction.trim().equals("")){
            sort=Sort.unsorted();
        }else sort=Sort.by(direction,sortBy);

        Pageable pageable = PageRequest.of(page, size, sort);
        Page<CourseResponseV2> page1=courseRepository.findAllByStatusV2(title,status,pageable);

        PageResponse<CourseResponseV2>  pageResponse= new PageResponse<>();

        pageResponse.setPage(page1.getTotalPages());
        pageResponse.setSize(page1.getSize());
        pageResponse.setItems(page1.getContent());
        pageResponse.setTotalPages(page1.getTotalPages());
        pageResponse.setTotalItems(page1.getTotalElements());
        pageResponse.setLast(page1.isLast());

        return pageResponse;
    }
}

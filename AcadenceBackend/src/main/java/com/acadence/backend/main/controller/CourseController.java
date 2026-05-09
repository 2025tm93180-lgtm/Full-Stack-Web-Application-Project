package com.acadence.backend.main.controller;

import com.acadence.backend.main.model.Course;
import com.acadence.backend.main.service.CourseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/courses")
@CrossOrigin
public class CourseController {

    @Autowired
    private CourseService courseService;

    @GetMapping
    public List<Course> getCourses() {
        return courseService.getAllCourses();
    }

    @GetMapping("/{id}")
    public Course getCourse(@PathVariable Long id) {
        return courseService.getCourseById(id);
    }

    @PostMapping
    public Course addCourse(@RequestBody Course course,
                            @RequestParam String role) {

        if (!"ADMIN".equals(role)) {
            throw new RuntimeException("Only ADMIN can create course");
        }

        return courseService.addCourse(course);
    }

}


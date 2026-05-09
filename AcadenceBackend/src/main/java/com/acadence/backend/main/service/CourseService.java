package com.acadence.backend.main.service;
import com.acadence.backend.main.model.Course;
import com.acadence.backend.main.repository.CourseRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
@Service
public class CourseService {
    @Autowired private CourseRepository repo;
    public Course addCourse(Course course) { return repo.save(course); }
    public List<Course> getAllCourses() { return repo.findAll(); }
    public Course getCourseById(Long id) { return repo.findById(id).orElse(null); }
}
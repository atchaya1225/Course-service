package com.example.service;

import com.example.entity.Course;
import com.example.entity.Lesson;
import com.example.exception.NotFoundException;
import com.example.repository.CourseRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class CourseService {

    private final CourseRepository courseRepository;

    public CourseService(CourseRepository courseRepository) {
        this.courseRepository = courseRepository;
    }

    @Transactional
    public Course create(Course course) {
        if (course.getLessons() != null) {
            for (Lesson l : course.getLessons()) {
                l.setCourse(course);
            }
        }
        return courseRepository.save(course);
    }

    public Course get(Long id) {
        return courseRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Course not found: " + id));
    }

    public List<Course> list() {
        return courseRepository.findAll();
    }

    @Transactional
    public Course update(Long id, Course incoming) {
        Course existing = courseRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Course not found: " + id));

        existing.setTitle(incoming.getTitle());
        existing.setDescription(incoming.getDescription());

        existing.replaceLessons(incoming.getLessons());

        return existing; // dirty checking will flush
    }

    public void delete(Long id) {
        if (!courseRepository.existsById(id)) {
            throw new NotFoundException("Course not found: " + id);
        }
        courseRepository.deleteById(id);
    }
}
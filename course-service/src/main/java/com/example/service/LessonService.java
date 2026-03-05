package com.example.service;

import com.example.entity.Course;
import com.example.entity.Lesson;
import com.example.exception.NotFoundException;
import com.example.repository.CourseRepository;
import com.example.repository.LessonRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class LessonService {

    private final LessonRepository lessonRepository;
    private final CourseRepository courseRepository;

    public LessonService(LessonRepository lessonRepository, CourseRepository courseRepository) {
        this.lessonRepository = lessonRepository;
        this.courseRepository = courseRepository;
    }

    /** Add a new lesson under a course */
    @Transactional
    public Lesson addToCourse(Long courseId, Lesson lesson) {
        Course course = courseRepository.findById(courseId)
                .orElseThrow(() -> new NotFoundException("Course not found: " + courseId));
        lesson.setCourse(course);
        return lessonRepository.save(lesson);
    }

    /** Fetch lessons by course */
    public List<Lesson> getByCourse(Long courseId) {
        return lessonRepository.findByCourseId(courseId);
    }

    /** Update lesson title/content */
    @Transactional
    public Lesson update(Long lessonId, Lesson incoming) {
        Lesson existing = lessonRepository.findById(lessonId)
                .orElseThrow(() -> new NotFoundException("Lesson not found: " + lessonId));
        existing.setTitle(incoming.getTitle());
        existing.setContent(incoming.getContent());
        return existing;
    }

    public void delete(Long lessonId) {
        if (!lessonRepository.existsById(lessonId)) {
            throw new NotFoundException("Lesson not found: " + lessonId);
        }
        lessonRepository.deleteById(lessonId);
    }
}

package com.example.controller;

import com.example.entity.Lesson;
import com.example.service.LessonService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin(origins="http://localhost:5173/")
@RestController
@RequestMapping("/api/lessons")
public class LessonController {

    private final LessonService service;

    public LessonController(LessonService service) {
        this.service = service;
    }

    @PostMapping("/course/{courseId}")
    public ResponseEntity<Lesson> addToCourse(@PathVariable Long courseId, @Valid @RequestBody Lesson lesson) {
        Lesson saved = service.addToCourse(courseId, lesson);
        return ResponseEntity.status(HttpStatus.CREATED).body(saved);
    }

    @GetMapping("/course/{courseId}")
    public List<Lesson> getByCourse(@PathVariable Long courseId) {
        return service.getByCourse(courseId);
    }

    @PutMapping("/{lessonId}")
    public Lesson update(@PathVariable Long lessonId, @Valid @RequestBody Lesson lesson) {
        return service.update(lessonId, lesson);
    }

    
    @DeleteMapping("/{lessonId}")
    public ResponseEntity<Void> delete(@PathVariable Long lessonId) {
        service.delete(lessonId);
        return ResponseEntity.noContent().build();
    }
}
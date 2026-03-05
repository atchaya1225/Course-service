package com.example.dto;

import java.util.List;

public record CourseResponse(
        Long id,
        String title,
        String description,
        List<Lessonresponse> lessons
) {}
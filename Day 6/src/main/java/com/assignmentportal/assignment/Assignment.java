package com.assignmentportal.assignment;

import java.time.LocalDate;

public record Assignment(
        long id,
        String title,
        String courseCode,
        String courseName,
        String description,
        LocalDate dueDate,
        String category,
        String icon,
        String accent
) {
}

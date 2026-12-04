package com.assignmentportal.assignment;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

@Service
public class AssignmentCatalog {
    private final List<Assignment> assignments = createAssignments();

    public List<Assignment> findAll() {
        return assignments;
    }

    public Optional<Assignment> findById(long id) {
        return assignments.stream().filter(assignment -> assignment.id() == id).findFirst();
    }

    private List<Assignment> createAssignments() {
        LocalDate today = LocalDate.now();
        return List.of(
                new Assignment(1, "Research paper: AI in education", "CS204", "Computer Science",
                        "Explore the impact of artificial intelligence on modern education. Submit a 1,500-word paper with cited sources.",
                        today.plusDays(2), "Research", "bi-cpu", "violet"),
                new Assignment(2, "Database design project", "CS301", "Database Systems",
                        "Design a normalized relational database for a real-world use case. Include an ER diagram and SQL schema.",
                        today.plusDays(5), "Project", "bi-database", "blue"),
                new Assignment(3, "Linear algebra problem set", "MA202", "Applied Mathematics",
                        "Complete exercises on matrices, eigenvalues, and linear transformations. Show your working clearly.",
                        today.plusDays(8), "Problem set", "bi-grid-3x3-gap", "orange"),
                new Assignment(4, "User experience case study", "DS110", "Design Fundamentals",
                        "Review a digital product and present your findings, user journey, and three practical recommendations.",
                        today.plusDays(12), "Case study", "bi-palette", "green"),
                new Assignment(5, "Networking lab report", "CS220", "Computer Networks",
                        "Document your network simulation, packet analysis, and conclusions from the lab exercise.",
                        today.plusDays(16), "Lab report", "bi-router", "pink")
        );
    }
}

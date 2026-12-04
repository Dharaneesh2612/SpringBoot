package com.assignmentportal.submission;

import java.time.Instant;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "submissions")
public class Submission {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private long assignmentId;
    private String assignmentTitle;
    private String courseCode;
    private String studentName;
    private String studentEmail;
    private String originalFilename;
    private String storedFilename;
    private Instant submittedAt;
    private String status;

    protected Submission() {
    }

    public Submission(
            long assignmentId,
            String assignmentTitle,
            String courseCode,
            String studentName,
            String studentEmail,
            String originalFilename,
            String storedFilename,
            Instant submittedAt,
            String status
    ) {
        this.assignmentId = assignmentId;
        this.assignmentTitle = assignmentTitle;
        this.courseCode = courseCode;
        this.studentName = studentName;
        this.studentEmail = studentEmail;
        this.originalFilename = originalFilename;
        this.storedFilename = storedFilename;
        this.submittedAt = submittedAt;
        this.status = status;
    }

    public Long getId() {
        return id;
    }

    public long getAssignmentId() {
        return assignmentId;
    }

    public String getAssignmentTitle() {
        return assignmentTitle;
    }

    public String getCourseCode() {
        return courseCode;
    }

    public String getStudentName() {
        return studentName;
    }

    public String getStudentEmail() {
        return studentEmail;
    }

    public String getOriginalFilename() {
        return originalFilename;
    }

    public String getStoredFilename() {
        return storedFilename;
    }

    public Instant getSubmittedAt() {
        return submittedAt;
    }

    public String getStatus() {
        return status;
    }
}

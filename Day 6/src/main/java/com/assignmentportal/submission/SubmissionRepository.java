package com.assignmentportal.submission;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

public interface SubmissionRepository extends JpaRepository<Submission, Long> {
    List<Submission> findByStudentEmailOrderBySubmittedAtDesc(String studentEmail);
}

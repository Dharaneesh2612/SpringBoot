package com.assignmentportal.submission;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.Instant;
import java.time.LocalDate;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.UUID;

import com.assignmentportal.assignment.Assignment;
import com.assignmentportal.assignment.AssignmentCatalog;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.Resource;
import org.springframework.core.io.UrlResource;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

@Service
public class SubmissionService {
    public static final String STUDENT_NAME = "Alex Morgan";
    public static final String STUDENT_EMAIL = "alex.morgan@campus.edu";

    private static final Set<String> ALLOWED_EXTENSIONS = Set.of("pdf", "doc", "docx", "ppt", "pptx", "zip");

    private final SubmissionRepository submissionRepository;
    private final AssignmentCatalog assignmentCatalog;
    private final Path uploadDirectory;

    public SubmissionService(
            SubmissionRepository submissionRepository,
            AssignmentCatalog assignmentCatalog,
            @Value("${app.upload-dir:./uploads}") String uploadDirectory
    ) {
        this.submissionRepository = submissionRepository;
        this.assignmentCatalog = assignmentCatalog;
        this.uploadDirectory = Path.of(uploadDirectory).toAbsolutePath().normalize();
    }

    public List<Submission> findStudentSubmissions() {
        return submissionRepository.findByStudentEmailOrderBySubmittedAtDesc(STUDENT_EMAIL);
    }

    @Transactional
    public Submission submit(long assignmentId, MultipartFile file) throws IOException {
        Assignment assignment = assignmentCatalog.findById(assignmentId)
                .orElseThrow(() -> new IllegalArgumentException("That assignment could not be found."));

        String originalFilename = safeOriginalFilename(file.getOriginalFilename());
        if (file.isEmpty() || originalFilename.isBlank()) {
            throw new IllegalArgumentException("Choose a file before submitting.");
        }

        String extension = extensionOf(originalFilename);
        if (!ALLOWED_EXTENSIONS.contains(extension)) {
            throw new IllegalArgumentException("Upload a PDF, Word, PowerPoint, or ZIP file.");
        }

        String storedFilename = UUID.randomUUID() + "." + extension;
        Path destination = uploadDirectory.resolve(storedFilename).normalize();
        if (!destination.startsWith(uploadDirectory)) {
            throw new IllegalArgumentException("The selected filename is not valid.");
        }

        Files.createDirectories(uploadDirectory);
        Files.copy(file.getInputStream(), destination);

        try {
            String status = LocalDate.now().isAfter(assignment.dueDate()) ? "Late" : "Submitted";
            return submissionRepository.save(new Submission(
                    assignment.id(),
                    assignment.title(),
                    assignment.courseCode(),
                    STUDENT_NAME,
                    STUDENT_EMAIL,
                    originalFilename,
                    storedFilename,
                    Instant.now(),
                    status
            ));
        } catch (RuntimeException exception) {
            try {
                Files.deleteIfExists(destination);
            } catch (IOException cleanupException) {
                exception.addSuppressed(cleanupException);
            }
            throw exception;
        }
    }

    public Resource loadSubmissionFile(long submissionId) throws IOException {
        Submission submission = submissionRepository.findById(submissionId)
                .filter(item -> STUDENT_EMAIL.equals(item.getStudentEmail()))
                .orElseThrow(() -> new IllegalArgumentException("That submission could not be found."));

        Path file = uploadDirectory.resolve(submission.getStoredFilename()).normalize();
        if (!file.startsWith(uploadDirectory)) {
            throw new IllegalArgumentException("The requested file is not valid.");
        }

        Resource resource = new UrlResource(file.toUri());
        if (!resource.exists() || !resource.isReadable()) {
            throw new IOException("The submitted file is no longer available.");
        }
        return resource;
    }

    private String safeOriginalFilename(String filename) {
        if (filename == null) {
            return "";
        }
        String normalized = filename.replace('\\', '/');
        return normalized.substring(normalized.lastIndexOf('/') + 1).trim();
    }

    private String extensionOf(String filename) {
        int dot = filename.lastIndexOf('.');
        if (dot < 0 || dot == filename.length() - 1) {
            return "";
        }
        return filename.substring(dot + 1).toLowerCase(Locale.ROOT);
    }
}

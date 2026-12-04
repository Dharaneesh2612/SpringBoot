package com.assignmentportal.web;

import java.io.IOException;
import java.time.LocalDate;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

import com.assignmentportal.assignment.Assignment;
import com.assignmentportal.assignment.AssignmentCatalog;
import com.assignmentportal.submission.Submission;
import com.assignmentportal.submission.SubmissionService;
import org.springframework.core.io.Resource;
import org.springframework.http.ContentDisposition;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
public class PortalController {
    private final AssignmentCatalog assignmentCatalog;
    private final SubmissionService submissionService;

    public PortalController(AssignmentCatalog assignmentCatalog, SubmissionService submissionService) {
        this.assignmentCatalog = assignmentCatalog;
        this.submissionService = submissionService;
    }

    @GetMapping("/")
    public String dashboard(Model model) {
        List<Assignment> assignments = assignmentCatalog.findAll();
        List<Submission> submissions = submissionService.findStudentSubmissions();
        Set<Long> submittedAssignmentIds = submissions.stream()
                .map(Submission::getAssignmentId)
                .collect(Collectors.toSet());
        long dueSoonCount = assignments.stream()
                .filter(assignment -> !submittedAssignmentIds.contains(assignment.id()))
                .filter(assignment -> !assignment.dueDate().isBefore(LocalDate.now()))
                .filter(assignment -> !assignment.dueDate().isAfter(LocalDate.now().plusDays(7)))
                .count();

        model.addAttribute("assignments", assignments);
        model.addAttribute("submissions", submissions);
        model.addAttribute("submittedAssignmentIds", submittedAssignmentIds);
        model.addAttribute("studentName", SubmissionService.STUDENT_NAME);
        model.addAttribute("studentEmail", SubmissionService.STUDENT_EMAIL);
        model.addAttribute("submittedCount", submittedAssignmentIds.size());
        model.addAttribute("dueSoonCount", dueSoonCount);
        model.addAttribute("completionPercent", assignments.isEmpty()
                ? 0
                : Math.round((double) submittedAssignmentIds.size() * 100 / assignments.size()));
        model.addAttribute("today", LocalDate.now());
        return "dashboard";
    }

    @PostMapping("/submissions")
    public String submit(
            @RequestParam long assignmentId,
            @RequestParam("file") MultipartFile file,
            RedirectAttributes redirectAttributes
    ) {
        try {
            submissionService.submit(assignmentId, file);
            redirectAttributes.addFlashAttribute("successMessage", "Your assignment was submitted successfully.");
        } catch (IllegalArgumentException exception) {
            redirectAttributes.addFlashAttribute("errorMessage", exception.getMessage());
        } catch (IOException exception) {
            redirectAttributes.addFlashAttribute("errorMessage", "We couldn't save that file. Please try again.");
        }
        return "redirect:/";
    }

    @GetMapping("/submissions/{id}/file")
    public ResponseEntity<Resource> download(@PathVariable long id) throws IOException {
        Resource file = submissionService.loadSubmissionFile(id);
        Submission submission = submissionService.findStudentSubmissions().stream()
                .filter(item -> item.getId() == id)
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException("That submission could not be found."));
        ContentDisposition disposition = ContentDisposition.attachment()
                .filename(submission.getOriginalFilename())
                .build();
        return ResponseEntity.ok()
                .contentType(MediaType.APPLICATION_OCTET_STREAM)
                .header(HttpHeaders.CONTENT_DISPOSITION, disposition.toString())
                .body(file);
    }
}

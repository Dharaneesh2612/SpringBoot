package com.assignmentportal;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

import com.assignmentportal.submission.Submission;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.domain.EntityScan;

@SpringBootApplication
@EntityScan(basePackageClasses = Submission.class)
public class AssignmentPortalApplication {

    public static void main(String[] args) throws IOException {
        Files.createDirectories(Path.of("data"));
        Files.createDirectories(Path.of("uploads"));
        SpringApplication.run(AssignmentPortalApplication.class, args);
    }
}

# Assignment Submission Portal

A Spring Boot student portal for browsing coursework, uploading assignment files, and checking submission history.

## Requirements

- Java 21+

## Run locally

```powershell
.\mvnw.cmd spring-boot:run
```

Open [http://localhost:8080](http://localhost:8080). The demo student is **Alex Morgan**; no sign-in is required in this student-only prototype.

## Features

- Dashboard with assignment, submission, and due-soon summaries
- Assignment list with all, to-do, and submitted filters
- Upload PDF, DOC, DOCX, PPT, PPTX, and ZIP files (up to 10 MB)
- Submission history with status and a download link for each uploaded file
- Local H2 database and `uploads` folder created automatically on startup

Assignment data is sample content generated with due dates relative to the current date. The local database is stored under `data/`.

package com.example.ApiSpring.Controller;

import com.example.ApiSpring.Model.Student;
import com.example.ApiSpring.Service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class StudentController {

    @Autowired
    StudentService s;

    @GetMapping("/students")
    public List<Student> getAllStudents() {
        return s.getAllStudents();
    }

    @GetMapping("/students/{rno}")
    public Student getStudentByRollNo(@PathVariable("rno") int rollno) {
        return s.getAllStudentRollNo(rollno);
    }

    @PostMapping("/students")
    public String addStudent(@RequestBody Student student) {
        return s.addStudent(student);
    }

    @PutMapping("/students")
    public String updateStudent(@RequestBody Student std) {
        return s.updateStudents(std);
    }

    @DeleteMapping("/students/{rno}")
    public String deleteId(@PathVariable("rno") int rollno) {
        return s.deleteStudentsByRollNo(rollno);
    }
}
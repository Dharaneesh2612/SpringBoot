package com.example.ApiSpring.Service;

import com.example.ApiSpring.Model.Student;
import org.springframework.beans.propertyeditors.StringTrimmerEditor;
import org.springframework.stereotype.Service;

import java.util.Arrays;
import java.util.List;

@Service
public class StudentService {

    List<Student> list = Arrays.asList(
            new Student(1, "Abi", "AIDS"),
            new Student(2, "Bala", "CSE"),
            new Student(3,"charlie","ece")
    );

    public List<Student> getAllStudents() {
        return list;
    }

    public Student getAllStudentRollNo(int rollno) {
        int index = 0;
        for (int i = 0; i < list.size(); i++) {
            if (list.get(i).getRno() == rollno) {
                index = i;
            }
        }
        return list.get(index);
    }

    public void addStudents(Student std) {
        list.add(std);

    }

    public String updateStudents(Student std) {

        int index = 0;
        boolean flag = false;

        for (int i = 0; i < list.size(); i++) {

            if (list.get(i).getRno() == std.getRno()) {
                index = i;
                flag = true;
                break;
            }
        }

        if (!flag) {
            return "No search elements";
        } else {
            list.set(index, std);
        }

        return "Student updated successfully";
    }
    public String deleteStudentsByRollNo(int rollno) {

        boolean removed = list.removeIf(student -> student.getId() == rollno);

        if (removed){
            return "Student deleted successfully";
        }else{
            return "Student not found";
        }
    }

    public String addStudent(Student student) {


        return "student added successfully";
    }
}
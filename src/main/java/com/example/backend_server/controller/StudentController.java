package com.example.backend_server.controller;

import com.example.backend_server.model.Student;
import com.example.backend_server.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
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
    @GetMapping("/student/{rollno}")
    public Student getStudentByRollNo(@PathVariable String rollno){
        return s.getStudentByRollNo(rollno);

    }
    @PostMapping("create-student")
    public ResponseEntity<String> createStudent(@RequestBody Student student){
        return s.createStudent(student);
    }

    @PutMapping("update/{rollno}")
    public String updateStudent(@PathVariable String rollno, @RequestBody Student updatedDetails){
        Student stu=s.updateStudent(rollno,updatedDetails);
        if(stu!=null) {
            return "Updated successfully";
        }else{
            return "Not updated";
        }
    }

    @DeleteMapping("delete/{rollNo}")
    public String deleteStudent(@PathVariable String rollNo){
        Boolean stu=s.deleteStudent(rollNo);
        if(stu!=true){
            return "Couldn't Delete";
        }
        else{
            return "Deleted Successfully";
        }
    }
}

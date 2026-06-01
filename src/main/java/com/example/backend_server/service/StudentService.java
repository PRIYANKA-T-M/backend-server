package com.example.backend_server.service;

import com.example.backend_server.model.Student;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@Service
public class StudentService {
//    Student student;
    List<Student> students= new ArrayList<>(Arrays.asList(
            new Student("Nethra", "24CC033", "Computer and Communication"),
            new Student("Jane", "24CC037", "Computer and Communication"),
            new Student("Bob", "24CC067", "Computer and Communication")
    ));
    public List<Student> getAllStudents() {

        return students;
    }
    public Student getStudentByRollNo(String rollno){
        for(Student student:students){
            if(student.getRollNo().equals(rollno)) {
                System.out.println(student);
                return student;
            }
        }
        return null;
//        Alternative method
//        int index=0;
//        boolean flag=true;
//        for(int i=0;i<students.size();i++){
//            if(students.get(i).getRollNo()==rollno){
//                index=i;
//                flag=false;
//            }
//        }
//        if(flag){
//            return new Student(0,"","");
//        }
//        else{
//            return students.get(index);
//        }
    }
    public ResponseEntity<String> createStudent(Student student){
        students.add(student);
        return ResponseEntity.ok("Successfully created");

    }
    public Student updateStudent(String rollNo,Student updatedDetails){
        for(Student student:students){
            if(student.getRollNo().equalsIgnoreCase(rollNo)){
                String name= updatedDetails.getName();
                String dept=updatedDetails.getDept();
                student.setName(name);
                student.setDept(dept);
                return student;
            }

        }
        return null;
    }
    public Boolean deleteStudent(String rollNo){
        for(Student student:students){
            if(student.getRollNo().equalsIgnoreCase(rollNo)){
                return students.remove(student);

            }
        }
        return false;

    }
}

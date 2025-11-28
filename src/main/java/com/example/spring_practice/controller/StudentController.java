package com.example.spring_practice.controller;

import com.example.spring_practice.model.StudentModel;
import com.example.spring_practice.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class StudentController {

    private final StudentService studentService;
    @Autowired
    public StudentController(StudentService studentService){
        this.studentService = studentService;
    }
    @GetMapping("students")
    public List<StudentModel> getstudents(){
         return studentService.getStudents();
    }

    @GetMapping("students/{roll}")
    public StudentModel getStudentById(@PathVariable("roll")int roll){
        return studentService.getStudentById(roll);
    }

    @PostMapping("students")
    public String addstudent(@RequestBody StudentModel studentModel){
        studentService.addstudent(studentModel);
        return "Added successfully";
    }

    @PutMapping("students")
    public String updatestudent(@RequestBody StudentModel studentModel){
        studentService.updatestudent(studentModel);
        return "Updated successfully";
    }

    @DeleteMapping("students")
    public String deleteStudent(@RequestBody StudentModel studentModel){
         return   studentService.deleteStudent(studentModel);
       // return  "Deleted Successfully";
    }
}

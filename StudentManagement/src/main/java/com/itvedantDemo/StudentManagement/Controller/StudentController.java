package com.itvedantDemo.StudentManagement.Controller;

import com.itvedantDemo.StudentManagement.Entity.Student;
import com.itvedantDemo.StudentManagement.Service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/student")
public class StudentController {

    @Autowired
    private StudentService studentService;

    @GetMapping("/hello")
    public String welcome(){
        return "Hello welcome to SprintBoot!";
    }

    @GetMapping("/all")
    public List<Student> getAllStudents(){
        return studentService.getAllStudents();
    }

    @PostMapping("/add")
    public String addStudent(@RequestBody Student s){

        studentService.addStudent(s);
        return  "Student Added Successfully";
    }

    @PostMapping("/addmultiple")
    public String addStudents(@RequestBody List<Student> students){
        studentService.addStudents(students);
        return "Students added Successfully";
    }

    @GetMapping("/getby/{id}")
    public Student getById(@PathVariable Integer id){
        return studentService.getByStudentId(id);
    }

    @DeleteMapping("/deleteby/{id}")
    public String deleteById(@PathVariable Integer id){
        studentService.deleteById(id);
        return "Student Deleted with ID: " + id;
    }

    @PatchMapping("updateby/{id}")
    public String updateById(@PathVariable Integer id, @RequestBody Student s){
        studentService.updateById(id, s);
        return "Data updated successfully with id: " + id;
    }
}

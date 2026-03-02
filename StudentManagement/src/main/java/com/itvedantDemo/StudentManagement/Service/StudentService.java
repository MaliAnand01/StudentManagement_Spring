package com.itvedantDemo.StudentManagement.Service;

import com.itvedantDemo.StudentManagement.Entity.Student;
import com.itvedantDemo.StudentManagement.Repo.StudentRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentService {

    @Autowired
    private StudentRepo studentRepo;


    public List<Student> getAllStudents() {
        return studentRepo.findAll();
    }

    public void addStudent(Student s){
        studentRepo.save(s);
    }

    public Student getByStudentId(Integer id) {
        return studentRepo.findById(id).orElse(null);
    }

    public void deleteById(Integer id) {
        studentRepo.deleteById(id);
    }

    public void updateById(Integer id, Student s) {
        Student existing = studentRepo.findById(id)
                .orElseThrow(() -> new RuntimeException("Student not found with id: " + id));

        existing.setName(s.getName());
        existing.setAge(s.getAge());
        existing.setAddress(s.getAddress());
        existing.setCourse(s.getCourse());
        studentRepo.save(existing);
    }

    public void addStudents(List<Student> students) {
        studentRepo.saveAll(students);
    }
}

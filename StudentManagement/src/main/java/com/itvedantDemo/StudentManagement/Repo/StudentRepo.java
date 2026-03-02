package com.itvedantDemo.StudentManagement.Repo;

import com.itvedantDemo.StudentManagement.Entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface StudentRepo extends JpaRepository<Student, Integer> {


    List<Student> name(String name);
}

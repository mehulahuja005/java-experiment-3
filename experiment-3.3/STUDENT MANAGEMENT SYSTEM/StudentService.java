package com.example.student.service;

import com.example.student.dao.StudentDAO;
import com.example.student.entity.Student;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class StudentService {

    @Autowired
    private StudentDAO dao;

    public void register(Student s) { dao.addStudent(s); }
    public Student find(int id) { return dao.getStudent(id); }
    public List<Student> all() { return dao.getAllStudents(); }
    public void update(Student s) { dao.updateStudent(s); }
    public void delete(int id) { dao.deleteStudent(id); }
}

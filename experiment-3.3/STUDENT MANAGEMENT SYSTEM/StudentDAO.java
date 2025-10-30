package com.example.student.dao;

import com.example.student.entity.Student;
import java.util.List;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

@Repository
@Transactional
public class StudentDAO {

    @Autowired
    private SessionFactory sessionFactory;

    public void addStudent(Student s) {
        sessionFactory.getCurrentSession().save(s);
    }

    public Student getStudent(int id) {
        return sessionFactory.getCurrentSession().get(Student.class, id);
    }

    public List<Student> getAllStudents() {
        return sessionFactory.getCurrentSession().createQuery("from Student", Student.class).list();
    }

    public void updateStudent(Student s) {
        sessionFactory.getCurrentSession().update(s);
    }

    public void deleteStudent(int id) {
        Student s = getStudent(id);
        if (s != null) sessionFactory.getCurrentSession().delete(s);
    }
}

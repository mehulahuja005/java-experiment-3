package com.example.student;

import com.example.student.config.AppConfig;
import com.example.student.entity.Student;
import com.example.student.service.StudentService;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class MainApp {
    public static void main(String[] args) {
        AnnotationConfigApplicationContext context = new AnnotationConfigApplicationContext(AppConfig.class);

        StudentService service = context.getBean(StudentService.class);

        Student s = new Student("Mehul", "CSE", 50000);
        service.register(s);
        System.out.println(" Student registered!");

        
        System.out.println(" All Students:");
        for (Student st : service.all()) {
            System.out.println(st.getId() + " | " + st.getName() + " | " + st.getCourse() + " | " + st.getFees());
        }

        context.close();
    }
}

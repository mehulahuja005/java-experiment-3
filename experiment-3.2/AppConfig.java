package springdemo;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class AppConfig {

    @Bean
    public Student studentBean() {
        return new Student("Mehul Ahuja");
    }

    @Bean
    public College collegeBean() {
        return new College(studentBean());
    }
}

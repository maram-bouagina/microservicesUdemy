package com.maram.teacher;

import com.maram.teacher.entities.Teacher;
import com.maram.teacher.repositories.TeacherRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.web.reactive.function.client.WebClient;
@EnableFeignClients
@SpringBootApplication
public class TeacherApplication {

	public static void main(String[] args) {
		SpringApplication.run(TeacherApplication.class, args);
	}
    @Bean
    CommandLineRunner commandLineRunner(TeacherRepository teacherRepository) {
        return args -> {
            teacherRepository.save(Teacher.builder()
                    .firstName("Maram")
                    .lastName("Bouagina").DepCode("IT")
                    .build());

        };
    }
    @Bean
    public WebClient webClient(){
        return WebClient.builder().build();
    }
}

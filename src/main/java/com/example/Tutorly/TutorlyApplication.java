package com.example.Tutorly;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
import org.springframework.scheduling.annotation.EnableAsync;

@EnableAsync
@SpringBootApplication
@EnableJpaRepositories("com.example.Tutorly.repository")
public class TutorlyApplication {

	public static void main(String[] args) {
		SpringApplication.run(TutorlyApplication.class, args);
	}

}

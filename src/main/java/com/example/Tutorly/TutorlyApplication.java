package com.example.Tutorly;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableAsync;

@EnableAsync
@SpringBootApplication
public class TutorlyApplication {

	public static void main(String[] args) {
		SpringApplication.run(TutorlyApplication.class, args);
	}

}

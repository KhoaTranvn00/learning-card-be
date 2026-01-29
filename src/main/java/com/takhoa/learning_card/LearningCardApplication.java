package com.takhoa.learning_card;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;

@SpringBootApplication
@EnableJpaAuditing
public class LearningCardApplication {

	public static void main(String[] args) {
		SpringApplication.run(LearningCardApplication.class, args);
	}

}

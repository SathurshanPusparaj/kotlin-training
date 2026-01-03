package com.projectx.kotlin.training;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class TrainingApplication {

	static void main(String[] args) {
		SpringApplication.run(TrainingApplication.class, args);

		UserService service = new UserService();
		User user = service.createUser("sathurshan", "sathurshan@example.com");
		System.out.println(user);
	}

}

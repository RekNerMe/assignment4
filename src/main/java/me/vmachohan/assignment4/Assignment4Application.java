package me.vmachohan.assignment4;

import me.vmachohan.assignment4.model.Student;
import me.vmachohan.assignment4.repository.PersonRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import java.util.List;

@SpringBootApplication
public class Assignment4Application {

	public static void main(String[] args) {
		SpringApplication.run(Assignment4Application.class, args);
	}

	@Bean
	CommandLineRunner test(
			PersonRepository repo) {
		return args -> {
			// This will create tables and insert data
			Student student = new Student("John", "john@test.com", List.of("Math", "Physics"));
			repo.save(student);
			System.out.println("Data saved! Check database now.");
		};
	}
}

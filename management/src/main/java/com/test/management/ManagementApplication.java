package com.test.management;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.security.crypto.password.PasswordEncoder;

import com.test.management.entity.User;
import com.test.management.repository.StudentRepository;
import com.test.management.repository.UserRepository;

@SpringBootApplication
public class ManagementApplication implements CommandLineRunner {

	public static void main(String[] args) {
		SpringApplication.run(ManagementApplication.class, args);
	}

	@Autowired
	private StudentRepository studentRepository;

	@Override
	public void run(String... args) throws Exception {
//		Student student1 = new Student("Ritik", "Rawat", "ritik@gmail.com");
//		studentRepository.save(student1);
//		Student student2 = new Student("Karan", "Rawat", "karan@gmail.com");
//		studentRepository.save(student2);
//		Student student3 = new Student("Ankit", "Rawat", "ankit@gmail.com");
//		studentRepository.save(student3);
	}

	@Bean
	CommandLineRunner init(UserRepository userRepository, PasswordEncoder encoder) {
	    return args -> {
	        if (userRepository.findByUsername("admin") == null) {
	            userRepository.save(new User("admin", encoder.encode("admin123"), "ADMIN"));
	        }
	        if (userRepository.findByUsername("teacher") == null) {
	            userRepository.save(new User("teacher", encoder.encode("teacher123"), "TEACHER"));
	        }
	    };
	}

	
}

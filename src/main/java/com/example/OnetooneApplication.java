package com.example;

import com.example.entity.Passport;
import com.example.entity.Person;
import com.example.repository.PassportRepository;
import com.example.repository.PersonRepository;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
@AllArgsConstructor
@SpringBootApplication
public class OnetooneApplication implements CommandLineRunner {
	private final PersonRepository personRepository;
	private final PassportRepository passportRepository;

	public static void main(String[] args) {
		SpringApplication.run(OnetooneApplication.class, args);
	}

	@Override
	public void run(String... args) throws Exception {
		Person p1 = new Person();
		p1.setName("John");
		p1.setAddress("kolkata");
		Passport pw = new Passport();
		pw.setCountry("India");
		pw.setState("New York");
		pw.setValidity(3);
		p1.setPassport(pw);
		pw.setPerson(p1);
		personRepository.save(p1);
		passportRepository.save(pw);
		System.out.println(" done");

		System.out.println("from person to passport---------------------");

		Person p=personRepository.findById(1).get();
		System.out.println(p);

	}
}

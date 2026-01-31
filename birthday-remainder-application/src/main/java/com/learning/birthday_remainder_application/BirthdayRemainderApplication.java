package com.learning.birthday_remainder_application;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
@EnableScheduling
public class BirthdayRemainderApplication {

	public static void main(String[] args) {

        SpringApplication.run(BirthdayRemainderApplication.class, args);
	}

}

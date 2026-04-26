package com.example.Music_Project;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;


@SpringBootApplication
public class MusicProjectApplication {

	public static void main(String[] args) {
		SpringApplication.run(MusicProjectApplication.class, args);
	}

}

package com.example.fstpro;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class FstproApplication {

	public static void main(String[] args) {
		System.setProperty("user.name", "springuser");
		SpringApplication.run(FstproApplication.class, args);
	}

}

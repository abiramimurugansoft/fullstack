package com.example.hospitalmanagementapp;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cache.annotation.EnableCaching;

@SpringBootApplication
@EnableCaching
public class HospitalmanagementappApplication {

	public static void main(String[] args) {
		SpringApplication.run(HospitalmanagementappApplication.class, args);
	}

}

package com.example.backend;

import org.springframework.boot.SpringApplication;

public class TestAmphionBackendApplication {

	public static void main(String[] args) {
		SpringApplication.from(AmphionBackendApplication::main).with(TestcontainersConfiguration.class).run(args);
	}

}

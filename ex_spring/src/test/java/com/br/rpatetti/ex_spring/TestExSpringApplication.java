package com.br.rpatetti.ex_spring;

import org.springframework.boot.SpringApplication;

public class TestExSpringApplication {

	public static void main(String[] args) {
		SpringApplication.from(ExSpringApplication::main).with(TestcontainersConfiguration.class).run(args);
	}

}

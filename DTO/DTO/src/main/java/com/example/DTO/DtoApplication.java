package com.example.DTO;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.jdbc.autoconfigure.DataSourceAutoConfiguration;

@SpringBootApplication()  //exclude = DataSourceAutoConfiguration.class - used when database not connected used for getting output in console
public class DtoApplication {

	public static void main(String[] args) {

		SpringApplication.run(DtoApplication.class, args);
//		System.out.println("Hello world");
	}

}

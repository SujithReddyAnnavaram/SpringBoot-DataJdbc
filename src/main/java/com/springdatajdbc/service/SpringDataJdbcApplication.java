package com.springdatajdbc.service;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.context.annotation.ComponentScan;

import com.springdatajdbc.repo.DataJdbcRepo;

@SpringBootApplication
@ComponentScan(basePackages = "com.springdatajdbc")
public class SpringDataJdbcApplication {

	public static void main(String[] args) {
		ConfigurableApplicationContext container = 
				SpringApplication.run(SpringDataJdbcApplication.class, args);
		
		DataJdbcRepo rep = container.getBean(DataJdbcRepo.class);
	            
		     Employee emp = container.getBean(Employee.class);
		     
		     emp.setId(6);
		     emp.setName("Ram");
		     emp.setFloor("2");
		     
		     rep.input(emp);
		     
		    
	}

}

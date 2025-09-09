package com.example.demo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

import com.spring.constructor.Student;
import com.spring.setter.Employee;

@SpringBootApplication(scanBasePackages = {"com.spring", "com.example"})
public class SpringBootBasicApplication implements CommandLineRunner {

	public static void main(String[] args) {
		SpringApplication.run(SpringBootBasicApplication.class, args);
		
	}
	
	@Autowired
	private ApplicationContext context;
	@Autowired
	private Student student;
	@Autowired
	private Employee employee;
	
	@Override
	public void run(String... args) throws Exception {
		System.out.println(student);
		System.out.println(employee);
		
		 System.out.println("==== All Beans Loaded by Spring ====");
	        String[] beanNames = context.getBeanDefinitionNames();
	        for (String beanName : beanNames) {
	            System.out.println(beanName);
	        }
		
	}

}

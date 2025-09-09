package com.spring.setter;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class EmployeeMain {
	
	public static void main(String args[])
	{
		//Create the IOC Container
		ApplicationContext context = new AnnotationConfigApplicationContext(AppConfig.class);
		//Get the Java Object that is the Spring Bean
		Employee employee = (Employee) context.getBean("employee");
		System.out.println(employee);
		//another way of creating bean if you dont know the bean name, access with class name like below 
		//Employee emp = context.getBean(Employee.class);
		//System.out.println(emp);
		
	}

}

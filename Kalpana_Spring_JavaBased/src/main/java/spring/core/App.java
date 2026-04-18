package spring.core;


import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import in.spring.resources.Java_Config;
import spring.core.entity.Employee;

public class App {

	public static void main(String[] args) {
		@SuppressWarnings("resource")
		ApplicationContext context = new AnnotationConfigApplicationContext(Java_Config.class);
		Employee emp = (Employee)context.getBean("employee");
		System.out.println(emp);
	}
	

}

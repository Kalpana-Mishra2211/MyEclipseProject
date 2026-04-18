package com.MainCLass;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import com.dao.DaoImp;
import com.spring.configuration.Configuration_File;
import com.spring.student.Address;
import com.spring.student.Student;
import com.spring.student.Teacher;
 


public class Main {

	public static void main(String[] args) {
		
    @SuppressWarnings("resource")
	ApplicationContext context = new AnnotationConfigApplicationContext(Configuration_File.class);
    System.out.print(context);
    DaoImp obj = context.getBean("daoimp",DaoImp.class);
    Teacher teacher = new Teacher("kalpana",101);
     obj.addData(teacher);
    
 	}

}

package com.spring.configuration;

import java.util.Properties;

import org.hibernate.SessionFactory;
import org.hibernate.boot.MetadataSources;
import org.hibernate.boot.registry.StandardServiceRegistry;
import org.hibernate.boot.registry.StandardServiceRegistryBuilder;
import org.hibernate.cfg.Environment;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;



@Configuration
@ComponentScan(basePackages="com.spring.student")
@ComponentScan(basePackages="com.dao")
public class Configuration_File {

	@Bean
	public SessionFactory sessionFactory() {
		Properties pro = new Properties();
		pro.put(Environment.DRIVER,"com.mysql.jdbc.Driver");
		pro.put(Environment.URL,"jdbc:mysql://localhost:3306/mydb");
		pro.put(Environment.USER,"root");
		pro.put(Environment.PASS,"root");
		pro.put(Environment.DIALECT,"org.hibernate.dialect.MySQLDialect");
		pro.put(Environment.SHOW_SQL,"true");
		pro.put(Environment.HBM2DDL_AUTO,"update");
		
		StandardServiceRegistry registry = new StandardServiceRegistryBuilder().applySettings
				(pro).build();
		MetadataSources metadataSource = new MetadataSources(registry);
		metadataSource.addAnnotatedClass(com.spring.student.Teacher.class);
		
		SessionFactory sessionFactory= (SessionFactory) metadataSource.buildMetadata().buildSessionFactory();
		
		return  sessionFactory;
	}

	}

package com.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.ViewResolver;
import org.springframework.web.servlet.view.InternalResourceViewResolver;

@Configuration
@ComponentScan(basePackages="com.Controllerv")
public class SpringConfig {

	@Bean
	 public ViewResolver viewResolver() {
		 InternalResourceViewResolver viewResolver = new InternalResourceViewResolver();
		 //viewResolver.setViewClass(JstlView.class);
		 viewResolver.setPrefix("/WEB-INF/");
		 viewResolver.setSuffix(".jsp");
		 return viewResolver;
	 }
}

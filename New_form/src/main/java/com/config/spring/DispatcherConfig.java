package com.config.spring;


import org.springframework.web.WebApplicationInitializer;
import org.springframework.web.context.support.AnnotationConfigWebApplicationContext;
import org.springframework.web.servlet.DispatcherServlet;

import jakarta.servlet.ServletContext;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRegistration;


public class DispatcherConfig implements WebApplicationInitializer{
	

	@Override
	public void onStartup(ServletContext servletContext) throws ServletException {
		AnnotationConfigWebApplicationContext annWebConfig = new AnnotationConfigWebApplicationContext();
		annWebConfig.register(SpringConfig.class);
		annWebConfig.setServletContext(servletContext);
		DispatcherServlet dispatcherServlet=new DispatcherServlet(annWebConfig);
		
		ServletRegistration.Dynamic servlet = servletContext.addServlet("dispatcher2",dispatcherServlet);
	
		servlet.setLoadOnStartup(1);
		servlet.addMapping("/");
		
		
	}

	
}

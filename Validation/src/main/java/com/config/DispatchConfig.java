package com.config;

import org.springframework.web.WebApplicationInitializer;
import org.springframework.web.context.support.AnnotationConfigWebApplicationContext;
import org.springframework.web.servlet.DispatcherServlet;

import jakarta.servlet.ServletContext;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRegistration;

public class DispatchConfig implements WebApplicationInitializer{

		

		@Override
		public void onStartup(ServletContext servletContext) throws ServletException {
			AnnotationConfigWebApplicationContext annWebConfig = new AnnotationConfigWebApplicationContext();
			annWebConfig.register(SpringConfig.class);
			annWebConfig.setServletContext(servletContext);
			
			ServletRegistration.Dynamic servlet = servletContext.addServlet("dispatcher3", new DispatcherServlet(annWebConfig));
		
			servlet.setLoadOnStartup(1);
			servlet.addMapping("/");
			
			
		}

		
	}



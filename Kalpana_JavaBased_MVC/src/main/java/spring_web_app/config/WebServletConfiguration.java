package spring_web_app.config;

import org.springframework.web.WebApplicationInitializer;
import org.springframework.web.context.support.AnnotationConfigWebApplicationContext;
import org.springframework.web.servlet.DispatcherServlet;

import jakarta.servlet.ServletContext;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRegistration;

public class WebServletConfiguration implements WebApplicationInitializer{
	
	public void onStartup(ServletContext ctr)throws ServletException{
	
	AnnotationConfigWebApplicationContext annWebConfig = new AnnotationConfigWebApplicationContext();
	annWebConfig.register(SpringConfig.class);
	annWebConfig.setServletContext(ctr);
	

	
	ServletRegistration.Dynamic servlet = ctr.addServlet("dispatcher", new DispatcherServlet(annWebConfig));
	servlet.setLoadOnStartup(1);
	servlet.addMapping("/");
	
	
	}

}

package in.spring.resources;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;

import spring.core.entity.Address;
import spring.core.entity.Employee;

@Configuration
@ComponentScan("spring.core.entity")
public class Java_Config{
	
}



/*public class Java_Config {
 
	@Bean("emp")
	public Employee employee() {
		Employee emp = new Employee(1,"kalpana","female",24442,address());
		return emp;
	}
	
	@Bean
	public Address address() {
		Address add = new Address("Nodia",2324);
		return add;}}*/

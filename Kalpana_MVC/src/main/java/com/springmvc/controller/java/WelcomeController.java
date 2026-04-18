package com.springmvc.controller.java;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
public class WelcomeController {
	
	@RequestMapping("/")
	public String Welcome(){
		System.out.println("Welcome MVC....");
		
	    return "index";
			
	}

}

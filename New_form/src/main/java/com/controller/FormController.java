package com.controller;


import com.formatter.PhoneFormatter;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.WebDataBinder;
import org.springframework.web.bind.annotation.InitBinder;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;


import com.model.UserDetails;

import jakarta.validation.Valid;



@Controller
@RequestMapping("/sign_in")
public class FormController {

	@RequestMapping("/Form")
	public String FormDisplay(Model m,UserDetails user) {
		m.addAttribute("user",user);
		return "Form_page";
	}
	
	@RequestMapping("/register")
	public String showResult(@Valid @ModelAttribute("user") UserDetails user ,BindingResult bindindresult) {
		System.out.print(String.valueOf(bindindresult));
		if(bindindresult.hasErrors()) {
			System.out.print("Error occur");
			return "Form_page";
		}
		return "showResult";
	}
	
	@InitBinder
	public void initBinder(WebDataBinder binder) {
		binder.addCustomFormatter(new PhoneFormatter());
	}
}

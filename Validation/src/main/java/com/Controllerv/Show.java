package com.Controllerv;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;

import com.Model.Model2;

import jakarta.validation.Valid;




@Controller
public class Show {

	@RequestMapping("/")
	public String Home(Model m , Model2 mode) {
		m.addAttribute("Model",mode);
		return "show";
	}
	
	
	@RequestMapping("/register")
	public String showResult(@Valid @ModelAttribute("Model") Model2 mode ,BindingResult result) {
		System.out.print(String.valueOf(result));
		if(result.hasErrors()) {
			System.out.print("Error occur");
			return "show";
		}
	
		return "page";
	}
}

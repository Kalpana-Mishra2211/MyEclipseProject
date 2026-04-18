package com.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.SessionAttributes;

import com.model.CalculatorDTO;
import com.model.EmailDTO;
import com.service.ResultService;

import jakarta.validation.Valid;

@Controller
@SessionAttributes("calculate")
public class MainController {

	@Autowired
	ResultService service;
	
	@RequestMapping("/")
	public String Main(Model mode,CalculatorDTO calculator) {
		mode.addAttribute("calculate",calculator);
		
		return "showCalculatorForm";
	}
	
	@RequestMapping("/processResult")
public String Process(Model mode,@Valid CalculatorDTO calculator,BindingResult result) {
		mode.addAttribute("calculate",calculator);
		mode.addAttribute(BindingResult.MODEL_KEY_PREFIX+"calculate",result);
		if(result.hasErrors()) {
		
			return "showCalculatorForm";
		}
		
		String appResult=service.ResultCalculate(calculator.getUserName(), calculator.getSecondName());
		mode.addAttribute("result",appResult);
		
		return "processResult";
	}
	
	@RequestMapping("/sendEmail")
	public String SendEmail(Model m,EmailDTO emaildto) {
		m.addAttribute("email",emaildto);
		return "emailPage";
	}
	
	@RequestMapping("/emailDone")
	public String EmailResult(Model m,EmailDTO emaildto) {
			m.addAttribute("email",emaildto);
		return "emailResult";
	}
	
	
	
}

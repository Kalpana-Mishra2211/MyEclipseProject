package com.kapil.main;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
@Controller
public class MainRunner {
@RequestMapping("/")
	public String runner() {
	System.out.println("Main Runner Working");
		return "/WEB-INF/KapilJsp.jsp";
	}
}

package spring_web_controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
public class HelloController {

	@RequestMapping("/")
	public String Hello() {
		System.out.print("hyyy...");
		return "index2";
		}
	
}

package spring_web_controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import Model.Reservation;

@Controller
@RequestMapping("/reservation")
public class ReservationController {
    
	@RequestMapping("/bookingForm")
	public String bookingForm() {
		
		return "reservation-page" ;
	}

@ModelAttribute
	public void addAttribut(@ModelAttribute("reservation") Reservation rev) {
		//Reservation rev=new Reservation();
		//model.addAttribute("reservation",rev);
	}
	
	@RequestMapping("/submitForm")
	public String submitForm(@ModelAttribute("reservation") Reservation rev){
		
		return "confirmation_page";
	}

}
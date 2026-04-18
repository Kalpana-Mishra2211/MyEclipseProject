package com.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.Model.Reservation;
import com.service.ReservationService;

import jakarta.validation.Valid;

@Controller
@RequestMapping("/reservation")
public class ReservationController {
	private ReservationService reservationservice;
	
	@Autowired(required=true)
	@Qualifier(value="reservationService")
	public void setReservationservice(ReservationService reservationservice) {
		this.reservationservice = reservationservice;
	}
    
	@RequestMapping("/bookingForm")
	public String bookingForm(Model model) {
		Reservation rev = new Reservation();
		model.addAttribute("reservation",rev);
		return "reservation";
	}
	
	@RequestMapping("/submitForm")
	public String submitForm(@Valid  @ModelAttribute("reservation") Reservation rev,BindingResult result){
		if(result.hasErrors()) {
			System.out.print("error");
			return "reservation";
		}
		this.reservationservice.addReservation(rev);
		return "confirm-page";
	}

	@RequestMapping("/check")
	public String check(Model model){
		 model.addAttribute("listCustomer", reservationservice.listAll());
		    return "show";
	}
	
	@RequestMapping("/search")
	public String search( ) {
		
		return "search-input";
	}
		
	@GetMapping(path="/getinfo")
	public String getinfo(@RequestParam(name="id") int id,Model model){
		 model.addAttribute("person" ,reservationservice.getReservationById(id));

		    return "search";
	}

	
	@RequestMapping("/delete")
	public String delete() {
		return "Cancle-box";
	}
	
	@GetMapping(path="/deleteReservation")
	public String deleteReservation(@RequestParam(name="id") int id){
		 reservationservice.deleteReservationById(id);
		return "delete";
	}
	

	@RequestMapping("/update")
	public String update(Model model) {
		Reservation rev = new Reservation();
		model.addAttribute("update",rev);
		return "updateForm";
	}

	@RequestMapping("/updateDetails")
	public String updateDetails(@ModelAttribute("update") Reservation rev) {
		reservationservice.updateReservation(rev);
		
		return "update";
	}

}
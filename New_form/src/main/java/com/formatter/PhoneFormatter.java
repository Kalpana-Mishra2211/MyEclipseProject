package com.formatter;

import java.text.ParseException;
import java.util.Locale;

import org.springframework.format.Formatter;

import com.model.Phone;

public class PhoneFormatter implements Formatter<Phone> {

	@Override
	public String print(Phone phone, Locale locale) {
		
		return phone.getCountryNo()+"-"+phone.getUserNo();
	}

	

	@Override
	public Phone parse(String completePhoneNumber, Locale locale) throws ParseException {
		Phone phone = new Phone();
		
		String[] PhoneNumberArray=completePhoneNumber.split("-");
		int index =completePhoneNumber.indexOf("-");
		
	if(index==-1) {
		phone.setCountryNo("91");
		phone.setUserNo(PhoneNumberArray[0]);
	}
	else {
		phone.setCountryNo(PhoneNumberArray[0]);
		phone.setUserNo(PhoneNumberArray[1]);
	}
	
				return phone;
	}

}

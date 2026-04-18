package com.spring.student;

import org.springframework.stereotype.Component;

@Component
public class Address {
	
	private int home_no;
	private String cityName;
	private int pinCode;
	@Override
	public String toString() {
		return "Address [home_no=" + home_no + ", cityName=" + cityName + ", pinCode=" + pinCode + "]";
	}
	public int getHome_no() {
		return home_no;
	}
	public void setHome_no(int home_no) {
		this.home_no = home_no;
	}
	public String getCityName() {
		return cityName;
	}
	public void setCityName(String cityName) {
		this.cityName = cityName;
	}
	public int getPinCode() {
		return pinCode;
	}
	public void setPinCode(int pinCode) {
		this.pinCode = pinCode;
	}
	
	public void done() {
		System.out.print("its done");
	}
}

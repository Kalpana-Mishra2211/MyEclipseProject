package com.model;

import jakarta.validation.constraints.AssertTrue;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Size;

public class UserDetails {
    
	
	@NotBlank(message="Your Name filed should not be empty")
	@Size(min=3,max=15,message="Your name should be between 3-15")
	private String name;
	@NotBlank(message="UserName filed should not be empty")
	private String userName;
	@NotBlank(message="Password filed should not be empty")
	@Size(min=8 ,message="Password should be min 8 words")
	private String password;
	
	private String city;
	
	private String hobby;
	
	private String Gender;
	
	private Communicate communicate;
	
	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getPassword() {
		return password;
	}
	public void setPassword(String password) {
		this.password = password;
	}
	public String getCity() {
		return city;
	}
	public void setCity(String city) {
		this.city = city;
	}
	public String getHobby() {
		return hobby;
	}
	public void setHobby(String hobby) {
		this.hobby = hobby;
	}
	public String getGender() {
		return Gender;
	}
	public void setGender(String gender) {
		Gender = gender;
	}

	public String getUserName() {
		return userName;
	}

	public void setUserName(String userName) {
		this.userName = userName;
	}

	public Communicate getCommunicate() {
		return communicate;
	}

	public void setCommunicate(Communicate communicate) {
		this.communicate = communicate;
	}
	
	
}

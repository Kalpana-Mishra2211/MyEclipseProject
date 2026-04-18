package com.model;

import jakarta.validation.constraints.AssertTrue;
import jakarta.validation.constraints.NotEmpty;

public class CalculatorDTO {

@NotEmpty
private String userName;
@NotEmpty
private String SecondName;
@AssertTrue
private boolean termAndCondition;
public String getUserName() {
	return userName;
}
public void setUserName(String userName) {
	this.userName = userName;
}
public String getSecondName() {
	return SecondName;
}
public void setSecondName(String secondName) {
	SecondName = secondName;
}
public boolean isTermAndCondition() {
	return termAndCondition;
}
public void setTermAndCondition(boolean termAndCondition) {
	this.termAndCondition = termAndCondition;
}
}

package com.model;

public class Phone {
private String countryNo;
private String userNo;

@Override
public String toString() {
	return "" + countryNo + "-" + userNo + "";
}
public String getCountryNo() {
	return countryNo;
}
public void setCountryNo(String countryNo) {
	this.countryNo = countryNo;
}
public String getUserNo() {
	return userNo;
}
public void setUserNo(String userNo) {
	this.userNo = userNo;
}


}

package spring.core.entity;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class Address {
@Value("Noida")
private String city;
@Value("3435")
private int h_no;


public Address() {
	super();
}
public Address(String city, int h_no) {
	super();
	this.city = city;
	this.h_no = h_no;
}
public String getCity() {
	return city;
}
public void setCity(String city) {
	this.city = city;
}
public int getH_no() {
	return h_no;
}
public void setH_no(int h_no) {
	this.h_no = h_no;
}
@Override
public String toString() {
	return "Address [city=" + city + ", h_no=" + h_no + "]";
}

}

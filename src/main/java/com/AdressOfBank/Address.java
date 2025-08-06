package com.AdressOfBank;

public class Address {
	private String street;
	private String city;
	
	
	
	public Address() {
	System.out.println("this is Default Constructor in Address");
	}
	public Address(String street, String city) {
		System.out.println("This is parameterized Constructor");
		this.street = street;
		this.city = city;
	}
	public String getStreet() {
		return street;
	}
	public void setStreet(String street) {
		this.street = street;
	}
	public String getCity() {
		return city;
	}
	public void setCity(String city) {
		this.city = city;
	}
	@Override
	public String toString() {
		return "Address [street=" + street + ", city=" + city + "]";
	}
	
	
	

}

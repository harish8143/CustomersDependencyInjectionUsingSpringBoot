package com.MainMethod;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

import com.AdressOfBank.Address;
import com.CustomersBank.Customers;

public class App {
	public static void main (String[]args) {
		ApplicationContext context =new ClassPathXmlApplicationContext("Beans.xml");
		Customers customer=(Customers) context.getBean("Customers");
		System.out.println(customer);
		
		Address add=context.getBean("address",Address.class);
		System.out.println(add);
		
		
	}

}

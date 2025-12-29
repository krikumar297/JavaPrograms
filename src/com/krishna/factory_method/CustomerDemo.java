package com.krishna.factory_method;

import java.util.Scanner;

 class Customer{
	private int id;
	private String name;
	private double bill;
	
	public Customer(int id, String name, double bill) {
		super();
		this.id = id;
		this.name = name;
		this.bill =bill;
	}

	@Override
	public String toString() {
		return "Customer [id=" + id + ", name=" + name + ", bill=" + bill + "]";
	}
	
	
	
	public static Customer getCustomerObject() {
		Scanner sc = new Scanner(System.in);
		
		System.out.print("Enter Customer Id : ");
		int c_id = Integer.parseInt(sc.nextLine());
		
		System.out.print("Enter Customer Name : ");
		String c_name = sc.nextLine();
		
		System.out.print("Enter Customer Bill : ");
		Double c_bill = sc.nextDouble();
		
		Customer c1 = new Customer(c_id, c_name, c_bill);
		
		return c1;
	}
}
 
 

public class CustomerDemo {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		System.out.print("How many Customer Object : ");
		int noOfObj = sc.nextInt();
		
		for(int i = 1; i< noOfObj; i++) {
			Customer cust = Customer.getCustomerObject();
			System.out.print(cust);
		}
		sc.close();
	}

}

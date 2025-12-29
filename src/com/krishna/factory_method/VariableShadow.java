package com.krishna.factory_method;

 class Student {
	private int roll = 101;
	private String name = "Krishna";
	static String address = "Ameerpet Hostel";
	
	public  void accept(int roll, String name) {
		String address = "nit campus";
		System.out.println("Roll is : "+roll);
		System.out.println("Name is : "+name);
		System.out.println("Address is : "+address);
	}

}
 
 public class VariableShadow{
	 public static void main(String[] args) {
		Student s1 = new Student();
		s1.accept(201, "Alen");
	}
 }


package com.krishna.inheritance;

class Parent{
	public void house() {
		System.out.println("3 BHK House");
		}
}
class Child extends Parent{
	public void car() {
		System.out.println("Audi Car");
		}
}

public class SingleInheritance {
	public static void main(String[] args) {
		Child child = new Child();
		child.house();
		child.car();
	
	}
}

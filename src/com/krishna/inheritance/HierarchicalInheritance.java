package com.krishna.inheritance;

class Employee{
	protected double salary;
	
	public Employee(double salary) {
		super();
		this.salary = salary;
	}
}

class Developer extends Employee{
	public Developer(double salary) {
		super(salary);
	}

	@Override
	public String toString() {
		return "Developer [salary=" + salary + "]";
	}
	
}

class Designer extends Employee{
	public Designer(double salary) {
		super(salary);
	}

	@Override
	public String toString() {
		return "Designer [salary=" + salary + "]";
	}
	
	
}

public class HierarchicalInheritance { // ConstructorChaninig
	public static void main(String[] args) {
		Developer dev = new Developer(60000);
		System.out.println(dev);
		
		Designer des = new Designer(25000);
		System.out.println(des);
	}

}

package com.krishna.encapsulation;

import java.util.Scanner;

 class Employee{
	private int emp_id;
	private String name;
	private double salary;
	
	public Employee(int emp_id, String name, double salary ) {
		if(name == null && salary <=0) {
			System.out.println("Error");
			System.exit(0);
			}
		this.emp_id = emp_id;
		this.name = name;
		this.salary = salary;
		
	}

	public int getEmp_id() {
		return emp_id;
	}

	public void setEmp_id(int emp_id) {
		this.emp_id = emp_id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public double getSalary() {
		return salary;
	}

	public void setSalary(double salary) {
		if(salary > this.salary) {
			this.salary = salary;
		}else {
			System.err.println("Negative Increment Not Allow");
			System.exit(0);
		}
	}

	@Override
	public String toString() {
		return "Employee [emp_id=" + emp_id + ", name=" + name + ", salary=" + salary + "]";
	}

}
 
 
 
 public class EmployeeDemo{
	 public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		System.out.print("Enter the employee id : ");
		int empId = sc.nextInt();
		sc.nextLine();
		System.out.print("Enter the employee name : ");
		String name = sc.nextLine();
		
		System.out.print("Enter the employee salary : ");
		double salary = sc.nextDouble();
		
		Employee krishna = new Employee(empId, name, salary);
		System.out.println(krishna);
		
		System.out.print("Enter the increment amount : ");
		Double increment = sc.nextDouble();
		
		krishna.setSalary(krishna.getSalary()+increment);
		System.out.println(krishna);
		
		double updatedSalary = krishna.getSalary(); 
		if(updatedSalary >= 100000) {
			System.out.print(krishna.getName()+ " is a Developer !!!");
		}else if(updatedSalary >= 50000) {
			System.out.print(krishna.getName()+" is a Designer !!!");
		}else {
			System.out.print(krishna.getName()+" is a Tester !!!");
		}
		
		sc.close();
		
	}
 }

package com.krishna.inheritance;

class TempEmp{
	protected int eid;
	protected String name;
	protected double salary;
	
	public TempEmp(int eid, String name, double salary) {
		super();
		this.eid=eid;
		this.name = name;
		this.salary = salary;
	}
}

class PempEmp extends TempEmp{
	protected String department;
	protected String designation;
	
	public PempEmp(int eid, String name, double salary, String department, String designation) {
		super(eid, name, salary);
		this.department = department;
		this.designation = designation;
	}

	@Override
	public String toString() {
		return "PempEmp [department=" + department + ", designation=" + designation + ", eid=" + eid + ", name=" + name
				+ ", salary=" + salary + "]";
	}
	
}

public class SingleLevelInheriteance {
	public static void main(String[] args) {
		PempEmp p = new PempEmp(1,"Mohan", 90000, "IT", "Developer");
		System.out.println(p);
	}
}

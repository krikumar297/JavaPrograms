package com.krishna.inheritance;

class Student{
	protected int id;
	protected String name;
	protected String address;
	
	public Student(int id, String name, String address ) {
		super();
		this.id = id;
		this.name = name;
		this.address = address;
	}

	@Override
	public String toString() {
		return "Student [id=" + id + ", name=" + name + ", address=" + address + "]";
	}
	
}
class Science extends Student{
	protected int physics;
	protected int chemistry;
	
	public Science(int id, String name, String address, int physics, int chemistry) {
		super(id, name, address);
		this.physics = physics;
		this.chemistry = chemistry;
		
	}

	@Override
	public String toString() {
		return "Science [physics=" + physics + ", chemistry=" + chemistry + "]";
	}
	
}

public class Multilevelinheritance {

}

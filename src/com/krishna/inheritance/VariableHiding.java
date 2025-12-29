package com.krishna.inheritance;

class Father{
	protected double balance = 50000;
}
class Son extends Father{
	protected double balance =18000; // Variable Hiding
	
	public void showBalance() {
		System.out.println("Father Balance is : "+super.balance);
		System.out.println("Son balance is : "+this.balance);
	}
	
}

public class VariableHiding {
	public static void main(String[] args) {
		Son son = new Son();
		son.showBalance();
	}

}

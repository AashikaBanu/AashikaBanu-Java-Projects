package com.banu;
public class Nonstatic {
	void divi(){
		System.out.println("hi");
	}
	
	public static void main(String[] args) {
     
		Nonstatic a=new Nonstatic();
		a.divi();
	}

}

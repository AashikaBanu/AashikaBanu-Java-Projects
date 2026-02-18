package com.banu;
public class Sample {
	public int add(int a,int b) {
		return a+b;
	}
	public int sub(int a,int b) {
		return a-b;
	}
	public int mul(int a,int b) {
		return a*b;
	}
	public int div(int a,int b) {
		return a/b;
	}
	
	public static void main(String[] args) {
		Sample op=new Sample();
		int sum=op.add(10, 20);
		System.out.println("your sum is "+ sum);
		int minus=op.sub(90, 100);
		System.out.println("your sub is "+minus);
		int ply=op.mul(2, 20);
		System.out.println("your mul is "+ply);
		int divi=op.div(10, 05);
		System.out.println("your div is "+sum);
	}

}
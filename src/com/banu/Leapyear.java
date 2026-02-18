package com.banu;
import java.util.Scanner;
public class Leapyear {
	public static void main (String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("enter the starting year:");
		int a= sc.nextInt();
		System.out.println("enter the ending year:");
	    int b= sc.nextInt();
	    
	    for(int year=a;year<b;year++) {
	    	if(year%4==0) {
	    		System.out.println(year);
	    	}
	    }
	}

}
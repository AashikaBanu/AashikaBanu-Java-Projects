package com.banu;
import java.util.*;
public class Prime {
	public static void main (String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("enter the value:");
		int a= sc.nextInt();
		int sum=0;
		
		for(int i=2;i<=a/2;i++) {
			if(a%i==0) {
				sum++;
				//break;
			}
			
		}
		if(sum==0 && a>1) {
			System.out.println("its a prime number");
			
		}
		else {
			System.out.println("not a prime number");
		}
		
	}

}

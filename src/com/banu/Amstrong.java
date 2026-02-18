package com.banu;
import java.util.Scanner;
public class Amstrong {
	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		System.out.println("enter the number:");
		int a=sc.nextInt();
		int digit;
		int sum=0;
		int temp=a;
		
		while(temp>0) {
			digit=temp%10;
			sum=sum+(digit*digit*digit);
			temp/=10;
		}
		 
		if(a==sum) {
			System.out.println("its an amstrong number!!!");
		}
		else {
			System.out.println("its not an amstrong number!!!");
			
		}
	}
	

}
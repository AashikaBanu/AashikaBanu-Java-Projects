package com.banu;
import java.util.Scanner;

public class Primerange {
	void printprime(int start,int end) 
	{
		for(int i=start;i<=end;i++) 
		{
			int count=0;
			for(int j=1;j<=i;j++) {
			    if(i%j==0) 
			     {
				   count++;	
			     }
		}
	  
	 if(count==1) 
	    {
			System.out.println(i);
		}
		
	}
	}
		
	
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("enter the starting value");
		int start=sc.nextInt();
		System.out.println("enter the ending value");
		int end=sc.nextInt();
		
		Primerange a =new Primerange();
		a.printprime(start,end);
		
		
		
	}

}
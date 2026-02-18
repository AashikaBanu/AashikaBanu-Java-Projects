package com.banu;
import java.util.*;

public class Vote
{
	public static void main(String[] args)
	{
	Scanner sc = new Scanner(System.in);
	
	System.out.println("do you have voter id(yes/no):");
	String b = sc.nextLine();
	
	System.out.println("your nationality:");
	String c = sc.nextLine();
	
	System.out.println("enter your age:");
	int a= sc.nextInt();
	
	
	
	if(a>=18) 
	{
		if (b=="yes")
		{
			if(c=="indian")
			{
				System.out.println("you are eligible to voting");
			}
			else
			{
				System.out.println("you are not eligible to voting");
			}
		}
		
		else
	    {
		  System.out.println("you are not eligible to voting");
		}
	}
	
	else
	{
		System.out.println("you are not eligible to voting");
	}
	
}
}

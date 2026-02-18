package com.banu;
import java.util.*;
public class Gradesystem 
{
	public static void main(String[] args) 
	{
		Scanner sc= new Scanner(System.in);
		
		int mark=0;
		int grade;
		while (mark>=0) 
		{
			System.out.println("enter your mark:");
			mark = sc.nextInt();
		
		 if(mark == -1) 
		 {
			 System.out.println("Program Terminated");	 
		 }
		 else 
		 {	
			if(mark>=90  && mark<=100)
			 {
			    grade=1;
			 }
			else if(mark>=75  && mark<=89)
			 {
				grade=2;	
			 }
			else if(mark>=50  && mark<=74)
			 {
				grade=3;	
			 }
			
			else
			 {
				grade=4;
			 }
		 
		
	         switch(grade) 
	          {
				case 1:
					System.out.println("Grade :A"); 
					break;
			    case 2:
			    	System.out.println("Grade:B"); 
					break;
			    case 3:
					System.out.println("Grade:C"); 
					break;
				default:
					System.out.println("sorry :( you are fail!!!"); 
					break;
					
	         }	
				}
					
			}
		}
}

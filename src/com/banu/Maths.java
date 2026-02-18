package com.banu;
import java.util.*;
public class Maths {

	public static void main(String[] args) {

         int a,b;
         Scanner n1 =new Scanner(System.in);
         System.out.println("Enter the first number");
         a= n1.nextInt();
         System.out.println("Enter the Second number");
         b= n1.nextInt();
         System.out.println("Enter the operation to executed");
         int c=n1.nextInt();
         
         if((a!=0) && (b!=0)){
        	 switch(c){
        		 case 1: 
        			 System.out.println("The add of two nums is: a="+ a +" b="+ b + " a+b= "+(a+b));
        			// break;
        		 case 2: 
        			 System.out.println("The add of two nums is: a="+ a +" b="+ b +" a-b= " +(a-b));
        			 //break;
        		 case 3: 
        			 System.out.println("The add of two nums is: a="+ a +" b="+ b + " a*b= "+(a*b));
        			 //break;
        		 case 4: 
        			 System.out.println("The add of two nums is: a="+ a +" b="+ b + " a/b= " +(a/b));
        			 //break;
        		 case 5: 
        			 System.out.println("The add of two nums is: a="+ a +" b="+ b +" a%b= "+(a%b));
        			 //break;
        		 default: 
        			 System.out.println("The given numbers are not valid");
        			 
        	 }
        	
         }
         
	}

}
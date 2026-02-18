package com.banu;
public class Singleinheritance {
	void mummy() {
		System.out.println("Hello my child!!!");
	}
	public static void main(String args[]) {
		Childs c= new Childs();
		c.daughter();
		c.mummy();
		Childs2 c2= new Childs2();
		c2.son();
		c2.mummy();
	}	
}
 

class Childs extends Singleinheritance
{
	void daughter() 
	{
	System.out.println("DIVI:Hello mummy");
	}


}
class Childs2 extends Singleinheritance
{
	void son() 
	{
	System.out.println("DIVA:Hello mummy");
	}
}
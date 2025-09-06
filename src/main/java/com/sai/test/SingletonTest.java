package com.sai.test;

import com.sai.ston.Printer;

public class SingletonTest 
{
	public static void main(String[] args) 
	{
		// get printer class object
		Printer p1 = Printer.getInstance();
		Printer p2 = Printer.getInstance();
		System.out.println(p1.hashCode()+" --- "+p2.hashCode());
		System.out.println("p1==p2 ? ::"+p1.equals(p2));
	}

}

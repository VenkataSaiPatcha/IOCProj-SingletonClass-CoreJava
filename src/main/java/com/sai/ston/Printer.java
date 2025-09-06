package com.sai.ston;

public class Printer 
{
	// Rule -1
	private static Printer INSTANCE;
	
	// Rule - 2
	private Printer()
	{
		System.out.println("Printer :: 0 - param constructor");
	}
	
	// Rule - 3
	// static factory method having singleton logic
	public static Printer getInstance()
	{
		if(INSTANCE==null)
			INSTANCE= new Printer();
		return INSTANCE;
	}
	public void printMessage(String msg)
	{
		System.out.println(msg);
	}
}

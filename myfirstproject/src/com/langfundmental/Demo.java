package com.langfundmental;

public class Demo {
	static int a = 10;
	String name  = "chintu";
	static {
		System.out.println(a);
	}
	{
		Demo d = new Demo();
		System.out.println(name);
	}
	
	

	public static void main(String[] args) {
		Demo d = new Demo();
		
			}

}

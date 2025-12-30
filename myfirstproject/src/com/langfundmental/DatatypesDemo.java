package com.langfundmental;

public class DatatypesDemo {
	static int id = 9;
	String name="srikanth";
	static {
		System.out.println(id);
	}
	{
		System.out.println(name);
	}
	static void Hi() {
		System.out.println("hi srikanth");
		int roll = 8;
		System.out.println(roll);
	}
	void Hello() {
		System.out.println(" hello chintu");
		String name ="sree";
	}

	public static void main(String[] args) {
		DatatypesDemo d = new DatatypesDemo();
		Hi();
		d.Hello();

	}

}

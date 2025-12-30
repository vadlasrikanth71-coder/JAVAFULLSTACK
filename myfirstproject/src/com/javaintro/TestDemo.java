package com.javaintro;

public class TestDemo {
	static int x =10;
	int y=20;

	public static void main(String[] args) {
		TestDemo d1= new TestDemo();
		TestDemo d2= new TestDemo();
		d1.x=100;
		d2.y=200;
		System.out.println("d1.x=" +d1.x);
		System.out.println("d2.x="+d2.x);
		System.out.println("d1.y="+d1.y);
		System.out.println("d1.y="+d2.y);

	}

}

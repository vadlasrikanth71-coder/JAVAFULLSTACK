package com.javaintro;

public class TestDemo1 {
	public static void hello() {
		System.out.println("Hello guys, good evening");
	}

	public static void main(String[] args) {
	System.out.println("main method started");
	System.out.println("***********************" +Thread.currentThread().getName());
	hello();
	TestDemo1 t = new TestDemo1();
	t.welcome();
	System.out.println("main method ended");

	}
	public  void welcome() {
		System.out.println("welcome to java world");
	}

}

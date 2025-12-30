package com.langfundmental;

public class Sample {
	static int a = 9;
	float b = 0.2f;
	void Good() {
		System.out.println(b);
		Bad();
	}
	static void Bad() {
		System.out.println(a);
	}

	public static void main(String[] args) {
		Sample s = new Sample();
		s.Good();

	}

}

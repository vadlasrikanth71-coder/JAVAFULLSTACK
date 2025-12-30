package com.langfundmental;

import java.util.Scanner;

public class StudentResult {

	int english;
	int telugu;
	int hindi;
	int maths;
	int science;
	int social;

	void calculatemarks(int e, int t, int h, int m, int sc, int s) {
		int totalmarks = e + t + h + m + sc + s;
		calculateaverage(totalmarks);
	}

	void calculateaverage(int totalmarks) {

		int totalaverage = totalmarks / 6;

	}

	void displayDetails() {
		System.out.println("English " + english);
		System.out.println("Telugu " + telugu);
		System.out.println("Hindi " + hindi);
		System.out.println("Maths " + maths);
		System.out.println("Science " + science);
		System.out.println("Social " + social);
		System.out.println("Total: " + (english + telugu + hindi + maths + science + social));
		System.out.println("Average " + (english + telugu + hindi + maths + science + social) / 6);

	}

	public static void main(String[] args) {
		StudentResult sr = new StudentResult();

		Scanner s = new Scanner(System.in);

		System.out.println("ENTER ENGLISH MARKS");
		sr.telugu = s.nextInt();
		System.out.println("ENTER TELUGU MARKS");
		sr.english = s.nextInt();
		System.out.println("ENTER MATHS MARKS");
		sr.maths = s.nextInt();
		System.out.println("ENTER HINDI MARKS");
		sr.hindi = s.nextInt();
		System.out.println("ENTER SCIENCE MARKS");
		sr.science = s.nextInt();
		System.out.println("ENTER SOCIAL MARKS");
		sr.social = s.nextInt();

		sr.displayDetails();

	}

}

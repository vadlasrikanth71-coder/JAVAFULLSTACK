package com.langfundmental;

public class student {
	int rollno;
	String name;
	int marks;
	boolean ispassed;
	{
		rollno = 27;
		name = "chintu";
		marks = 97;
		ispassed = true;
		display();

	}

	void hello() {

		rollno = 29;
		name = "vishnu";
		marks = 33;
		ispassed = false;
		display();

	}

	public static void main(String[] args) {
		student s = new student();

		s.hello();
	}

	void display() {

		System.out.println(rollno);
		System.out.println(name);
		System.out.println(marks);
		System.out.println(ispassed);

	}

}

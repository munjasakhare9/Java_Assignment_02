package com.demo.generics;

public class Program1<T> {

	public void m1(T arg) {
		System.out.println("Param Recieved : " + arg);
	}

	public static void main(String[] args) throws Exception {
		Program1 p1 = new Program1();

		p1.m1(10); // passing int value
		p1.m1("hi"); // passing String value
		p1.m1(100.51); // passing double value
		p1.m1(true); // passing boolean value
	}
}

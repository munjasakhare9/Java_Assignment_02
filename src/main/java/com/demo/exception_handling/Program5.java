package com.demo.exception_handling;

public class Program5 {

	static void check() throws ArithmeticException {
		System.out.println("Inside check function");
		throw new ArithmeticException("demo");
	}

	public static void main(String args[]) {
		System.out.println("Program started...");
		try {
			check();
    
		} catch (ArithmeticException e) {
			System.out.println("caught" + e);
		}
		System.out.println("Program ended...");
	}
}

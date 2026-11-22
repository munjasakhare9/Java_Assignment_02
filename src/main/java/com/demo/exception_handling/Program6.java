package com.demo.exception_handling;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

class AgeException extends Exception {
	AgeException(String msg) {
		super(msg);
	}

}

public class Program6 {
	public static void main(String args[]) throws IOException {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		System.out.println("Enter Your Age");
		int age = Integer.parseInt(br.readLine());
		try {
			if (age < 18) {
				AgeException ae = new AgeException("sorry You have to wait for " + (18 - age) + " Years");
				throw ae;
			}
			System.out.println("Congratulations you are eligible for Voting...");
		} catch (AgeException ae) {
			System.out.println(ae);
		}
	}
}

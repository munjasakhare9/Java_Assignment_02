package com.demo.exception_handling;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class Program1 {
	public static void main(String[] args){
		try (BufferedReader br = new BufferedReader(new FileReader("myfile.txt"))) {
			String str;
			while ((str = br.readLine()) != null) {
				System.out.println(str);
			}
		} catch (IOException ie) {
			System.out.println("I/O Exception " + ie);
		}
	}
}

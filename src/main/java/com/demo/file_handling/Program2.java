package com.demo.file_handling;

import java.io.FileOutputStream;
import java.io.IOException;

public class Program2 {
	public static void main(String[] args) throws IOException {
		FileOutputStream fout = new FileOutputStream("./myfile2.txt", true);
		String s = "IRCTC Website";
		char ch[] = s.toCharArray();
		for (int i = 0; i < s.length(); i++) {
			fout.write(ch[i]);
		}
		
		fout.close();
		System.out.println("hello");
	}
}

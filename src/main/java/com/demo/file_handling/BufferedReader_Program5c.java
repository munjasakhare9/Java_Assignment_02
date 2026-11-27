package com.demo.file_handling;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class BufferedReader_Program5c {
	public static void main(String[] args) throws IOException {
		BufferedReader br = new BufferedReader(new FileReader("file2.txt"));
		char[] s = new char[20];
		br.read(s, 2, 15);
		System.out.println(s);
		br.close();
	}
}

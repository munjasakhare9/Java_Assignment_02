package com.demo.file_handling;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class BufferedReader_Program5b {
	public static void main(String[] args) throws IOException {
		BufferedReader br = new BufferedReader(new FileReader("file2.txt"));
		String s1;
		while ((s1 = br.readLine()) != null) {
			System.out.println(s1);
		}
		br.close();
	}
}

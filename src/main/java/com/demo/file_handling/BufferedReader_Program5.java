package com.demo.file_handling;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class BufferedReader_Program5 {
	public static void main(String[] args) throws IOException {
		FileReader fr = new FileReader("file.txt");
		BufferedReader br = new BufferedReader(fr);
		int ch;
		while ((ch = br.read()) != -1) {
			System.out.print((char)ch);
		}
		br.close();
	}
}

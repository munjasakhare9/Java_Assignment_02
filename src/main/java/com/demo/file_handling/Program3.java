package com.demo.file_handling;

import java.io.FileInputStream;
import java.io.IOException;

public class Program3 {
	public static void main(String[] args) throws IOException {
		int i;
		FileInputStream fis = new FileInputStream("./myfile.txt");
		do {
			i = fis.read();
			if (i != -1) {
				System.out.print((char) i);
			}
		} while (i != -1);
		
		fis.close();
	}
}

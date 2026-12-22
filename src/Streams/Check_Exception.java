package Streams;
import java.io.*;
public class Check_Exception {
public static void main(String[] args) {
	try {
		FileReader file=new FileReader("student.txt");
		System.out.println("file open by sree");
		file.close();
	}
	catch(IOException e) {
		System.out.println(e.getMessage());
	}
}
}

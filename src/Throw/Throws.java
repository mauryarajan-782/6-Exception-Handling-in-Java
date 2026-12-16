package Throw;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;

class ReadAndWrite {
	
	void readFile() throws FileNotFoundException {
		
		FileInputStream fis=new FileInputStream("c:/abc.txt");
		//statements
	}
	void saveFile() throws FileNotFoundException {
		
		String text="this is demo";
		FileOutputStream fos=new FileOutputStream("c:/xyz.txt");
		//statements
	}
}

public class Throws {

	public static void main(String[] args) {
		
		ReadAndWrite rw=new ReadAndWrite();
		try {
			rw.readFile();
		}
		catch(FileNotFoundException e) {
			e.printStackTrace();
		}
		
		try {
			rw.saveFile();
		}
		catch(FileNotFoundException e) {
			e.printStackTrace();
		}
		System.out.println("hello");
	}

}
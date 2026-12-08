package TryCatchBlock;

import java.io.FileInputStream;

public class TryCatch {

	public static void main(String[] args) {
		
		try {
		FileInputStream fis=new FileInputStream("d:/abc.text");
		}
		catch(Exception e) {
			System.out.println(e);
		}
		System.out.println("hello");
	}

}
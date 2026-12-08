package TryCatchBlock;

import java.io.FileInputStream;

public class TryCatch2 {

	public static void main(String[] args) {
		
		try {
		FileInputStream fis=new FileInputStream("com.mysql.jdbc.Driver");
		}
		catch(Exception e) {
			System.out.println(e);
		}
		System.out.println("hello");
	}

}
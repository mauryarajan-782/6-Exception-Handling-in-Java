package CheckedandUncheckedException;

import java.io.FileInputStream;

public class ComplietimeException {

	public static void main(String[] args) {
		
		//FileInputStream fis=new FileInputStream("d:/abc.text");
		try {
			Class.forName("com.mysql.jdbc.Driver");
		}catch(Exception e) {
			System.out.println(e);
		}
	}

}
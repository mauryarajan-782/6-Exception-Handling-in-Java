package Throw;

public class Throw2 {

	public static void main(String[] args) {
		
		Throw2 t=new Throw2();
		t.divide();
		System.out.println("Hello");
		
	}
		void divide() {
			try {
				int a=100, b=0, c;
				c=a/b;	
				System.out.println(c);
			}
			catch(Exception e) {
				System.out.println(e);
			}
		}
}
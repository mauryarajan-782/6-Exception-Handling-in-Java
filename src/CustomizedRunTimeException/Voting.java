package CustomizedRunTimeException;

class UnderAgeException extends RuntimeException {
	
	UnderAgeException() {
		super("You are underage");
	}
	UnderAgeException(String message){
		super(message);
	}
}
public class Voting {

	public static void main(String[] args) {
		
		int age = 16;	
		
		try {
			if(age<18) {
				throw new UnderAgeException("You cannot vote as your age is below 18");
			}
			else {
				System.out.println("You can vote now...!!");
			}
		}
		catch(Exception e) {
			e.printStackTrace();
		}
		System.out.println("hello");

	}

}
package Throw;

import java.util.Scanner;

class YoungerAgeException extends RuntimeException {
	
	YoungerAgeException (String msg){
		
		super(msg);
	}
}	
class Voting {

	public static void main(String[] args) {
		
		Scanner s=new Scanner(System.in);
		System.out.println("Enter Your age : ");
		
		int age=s.nextInt();
		if(age<18) {
			throw new YoungerAgeException("You are not eligible for voting");
		}
		else {
			System.out.println("You are can vote successfully");
		}
		
	}
}
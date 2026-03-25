package basics.userInput;

import java.util.Scanner;

public class UserInput {
	
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter your name : ");
		String name = sc.nextLine();
		
		System.out.println("Enter your age : ");
		int age = sc.nextInt();
		
		System.out.println("Entered Name is : " + name);
		System.out.println("Entered Age is : " + age);
	}

}

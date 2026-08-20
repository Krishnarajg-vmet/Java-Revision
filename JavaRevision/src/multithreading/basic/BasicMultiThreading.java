package multithreading.basic;

public class BasicMultiThreading {
	
	public static void withdraw(double amount) {
		if(amount <= 0) {
			throw new IllegalArgumentException("Amount must be greater than zero");
		}
		
		System.out.println("Withdrawl successfully " + amount);
	}
	
	public static void main(String args[]) {
		int a = 10;
		int b = 0;
		
		//Exception Occurred in below line
		// int result = a / b;
		
		// System.out.println(result);
		
		//System.out.println("Program finished');
		
		//Handling exception using try / catch blocks
		
		try {
			int result = a/b;
		} catch (ArithmeticException e) {
			System.out.println("Program finished after exception: " + e);
		}
		
		int age = Integer.parseInt("25");
		
		System.out.println("Printed after catch block " + age);
		
		//NumberFormatException since ABC will not parse into integer
		//int id = Integer.parseInt("ABC");
		
		//System.out.println("Testing ParseInt with String " + id);
		
		try {
			int id = Integer.parseInt("ABC");
		} catch (NumberFormatException e) {
			System.out.println("Exception Type matched with NumberFormatException: " + e);
		}
		
		//Exception can be used since it is the parent class
		try {
			int result = a/b;
		} catch(Exception e) {
			System.out.println("Though it is ArithmeticException, \"Exception\" as general handles it");
		}
		
		//RuntimeException also used since RuntimeExceptions extends ArithmeticException and NumberFormatException
		
		try {
			int id = Integer.parseInt("ABC");
		} catch (RuntimeException e) {
			System.out.println("Though it is NumberFormatException, \"RuntimeException\" as general handles it");
		}
		
		//throw declares the exceptions but it was not handled below		
		//withdraw(-500);
		
		//System.out.println("After Withdraw");
		
		try {
			withdraw(-500);
			System.out.println("It will not be printed");
		} catch (IllegalArgumentException e) {
			System.out.println("Exception has been handled");
		}
	}

}

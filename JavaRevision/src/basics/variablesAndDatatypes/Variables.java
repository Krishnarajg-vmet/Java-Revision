package basics.variablesAndDatatypes;

public class Variables {
	
	public static void main(String[] args) {
		
		//Primitive Data types
		int age = 27; //int -> data type, age -> variable, 27 -> value [Variable initialized]
		char initial = 'G';
		boolean isMarried = false; 
		long userId = 123456L;
		double salary = 30000.00;
		
		//Non-Primitive Data types
		String name = "Krishnaraj G";
		String[] favPlaces = {"Delhi", "Venice", "South Korea"};
		
		System.out.println("Age " + age);
		System.out.println("Name " + name);
		System.out.println("Initial " + initial);
		System.out.println("Marital Status " + isMarried);
		System.out.println("User ID " + userId);
		System.out.println("Salary " + salary);
		System.out.println("Most Fav Place " + favPlaces[0]);
		
	}

}

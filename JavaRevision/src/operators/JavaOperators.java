package operators;

public class JavaOperators {

	public static void main(String[] args) {
		
		int a = 10;
		int b = 5;
		int c = 0;
		
		System.out.println("------Arithmetic Operators------");
		//Addition
		System.out.println("a + b = " + (a+b));
		
		//Subraction
		System.out.println("a - b = " + (a-b));
		
		//Multiplication
		System.out.println("a + b = " + (a*b));
		
		//Division
		System.out.println("a + b = " + (a/b));
		
		//Modulus
		System.out.println("a + b = " + (a%b));
		
		//Pre-Increment
		System.out.println("++a " + (++a));
		
		//Pre-Descrement
		System.out.println("--a " + (--a));
		
		//Post-Increment
		System.out.println("a++ " + (a++));
		
		//Post-Decrement
		System.out.println("a-- " + (a--));
		
		System.out.println("A and B after : " + a + ", " + b);
		
		System.out.println("------Assignment Operators------");
		
		c = a+b;
		System.out.println("Assigning value to C a+b " + c);
		
		c +=a;
		System.out.println("Assigning value to C c=c+a " + c);
		
		c -=a;
		System.out.println("Assigning value to C c=c-a " + c);
		
		c *=a;
		System.out.println("Assigning value to C c=c*a " + c);
		
		c /=a;
		System.out.println("Assigning value to C c=c/a " + c);
		
		System.out.println("------Relational Operators------");
		
		//Equal to
		System.out.println("is A equal to B : " + (a == b));
		
		//Not Equal to
		System.out.println("is A not equal to B : " + (a != b));
		
		//Greater Than
		System.out.println("is A Greater than B : " + (a > b));
		
		//Less Than
		System.out.println("is A Less than B : " + (a < b));
		
		//Greater Than or Equal to
		System.out.println("is A Greater than or Equal to B : " + (a >= b));
		
		//Less Than or Equal to
		System.out.println("is A Less than or Equal to B : " + (a <= b));
		
		
		System.out.println("------Logical Operators------");
		boolean A = true;
		boolean B = false;
		
		//&& LOGICAL AND
		System.out.println(" Logical AND operator : " +(A&&B));
		
		//|| LOGICAL OR
		System.out.println(" Logical OR operator : " +(A||B));
		
		//! LOGICAL NOT
		System.out.println(" Logical NOT operator : " + !(A&&B));
				
	}
}

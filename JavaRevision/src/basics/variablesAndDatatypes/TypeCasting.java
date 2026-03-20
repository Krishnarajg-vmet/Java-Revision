package basics.variablesAndDatatypes;

public class TypeCasting {
	
	public static void main(String[] args) {
		
		System.out.println("Widening Casting (Low to High)\n");
		
		//byte to short (byte -> short)
		byte b1 = 10;
		short s1 = b1;
		
		System.out.println("Byte " + b1 + " converted to short " + s1);
		
		//short to int (short -> int)
		short s2 = 100;
		int i1 = s2;
		
		System.out.println("Short " + s2 + " converted to int " + i1);
		
		//char to int (char -> int)
		char c1 = 'A';
		int i2 = c1;
		
		System.out.println("Char " + c1 + " converted to int " + i2);
		
		//int to long (int -> long)
		int i3 = 1000;
		long l1 = i3;
		
		System.out.println("Int " + i3 + " converted to long " + l1);
		
		//long to float (long -> float)
		long l2 = 1000L;
		float f1 = l2;
		
		System.out.println("Long " + l2 + " converted to float " + f1);
		
		//float to double (float -> double)
		float f2 = 10.5f;
		double d1 = f2;
		
		System.out.println("Float " + f2 + " converted to double " + d1);
		
		System.out.println("\nNarrowing Casting (High to Low)\n");
		
		double myDouble = 9.78;
		float myFloat   = (float) myDouble;
		long myLong     = (long) myFloat;
		int myInt       = (int) myLong;
		short myShort   = (short) myInt;
		byte myByte     = (byte) myShort;
		
		System.out.println("Double " + myDouble + " converted to Float " + myFloat);
		System.out.println("Float " + myFloat + " converted to Long " + myLong);
		System.out.println("Long " + myLong + " converted to Int " + myInt);
		System.out.println("Int " + myInt + " converted to Short " + myShort);
		System.out.println("Byte " + myShort + " converted to Float " + myByte);
		
		
	}
	

}

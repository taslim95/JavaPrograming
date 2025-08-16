package day3;

public class SwappingOfNos {
	/*Swapping of 2 Nos by using 3rd varriable
	 */
	public static void main(String[] args) {
		int a = 10, b = 20, temp;

		System.out.println("Before swapping: a = " + a + ", b = " + b);

		// Swapping using third variable
		temp = a;
		a = b;
		b = temp;

		System.out.println("After swapping: a = " + a + ", b = " + b);
	}
}
/*
 * Explanation:
Store the value of a in a temporary variable temp.
Assign the value of b to a.
Assign the value stored in temp to b.
Now a and b are swapped! 
 */


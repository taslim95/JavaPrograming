package day3;

public class SwappingOfTwoNumbers {
	/*
	 * Swapping of two numbers without using Third Variable
	 * 
	 */
public static void main(String[] args) {
	 int a = 10, b = 20;

     System.out.println("Before swapping: a = " + a + ", b = " + b);

     // Swapping without a third variable
     a = a + b;
     b = a - b;
     a = a - b;

     System.out.println("After swapping: a = " + a + ", b = " + b);
}
}
/*Explanation:
a = a + b; → a now holds the sum of both numbers.
b = a - b; → b is assigned the original value of a.
a = a - b; → a is assigned the original value of b.
This swaps the values of a and b without using an extra variable.
 * */

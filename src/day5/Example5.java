package day5;
/*
 * print :1...........10
 * 1 odd
 * 2 even 
 * 3 odd
 * 4 even
 * ........
 * 10 even
 * ------------using Looping statement inside Conditional Statement
 */
public class Example5 {
	public static void main(String[] args) {
		int i=1;
		while(i<=10) {
			if(i%2==0) 
			{
				System.out.println(i +"  EVEN");
			}
			else 
			{
				System.out.println(i + "  ODD");
			}
			i++;
		}
		}

}

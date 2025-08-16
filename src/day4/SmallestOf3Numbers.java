package day4;

public class SmallestOf3Numbers {
		 public static void main(String[] args) {
		        int a = 10, b = 5, c = 8;
		        
		        int smallest;
		        
		        if (a <= b && a <= c) {
		            smallest = a;
		        } else if (b <= a && b <= c) {
		            smallest = b;
		        } else {
		            smallest = c;
		        }

		        System.out.println("The smallest number is: " + smallest);
		    }
	}



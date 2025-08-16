package Practice;

import java.util.Arrays;

public class ShiftingZerosArray {
	  public static void main(String[] args) {
		  int[] input = {1, 2, 0, 3, 0, 4, 9, 0, 3, 4};
	        int[] result = new int[input.length];
	        int index = 0;
	        
	        for (int num : input) {
	            if (num != 0) {
	                result[index++] = num;
	            }
	        }
	        
	        while (index < input.length) {
	            result[index++] = 0;
	        }
	        
	        System.out.println("Rearranged array: " + Arrays.toString(result));
	    }

}

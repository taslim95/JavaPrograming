package Practice;
/*
 * input 1203049034    output 1234934000
 */

public class ArrangingZerosAtTheEnd {
	public static void main(String[] args) {
        String input = "1203049034";
        
        String nonZero = "";
        String zeros = "";
        
        for (int i = 0; i < input.length(); i++) {
            char ch = input.charAt(i);
            if (ch == '0') {
                zeros += ch;
            } else {
                nonZero += ch;
            }
        }
        
        String result = nonZero + zeros;
        System.out.println("Rearranged number: " + result);
    }
}

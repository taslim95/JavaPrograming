package day2;

public class variableDemo {
	public static void main(String[] args) {
		
		//aproach 1
		int a;//declaration-------local variable
		int b=10;//declaration + initialization
		System.out.println(b);
		System.out.println("the value of a "+ (a=10));
		a=200;//re initialization
		
		//approach ---2
		int x=100,
				y=200,
				z=300;		
		
		//approach ----if all the variables are belongs to same data types
		System.out.println("_____________________________________________");
		System.out.println("the value of Variables  =  "+x+" "+y+" "+z);
		System.out.println("the vaue of x --"+ x);
		System.out.println("the vaue of y --"+ y);
		System.out.println("the vaue of z --"+ z);
		System.out.println("the concatination  : "+ "the sum of value : "+ (x+y));
		
		//single print statement
		System.out.print("the Value of X ,Y ,Z are as follows................"+x +y+z);
		String name= "taslim";
		System.out.println(name);
		
		//data types
		char ch='a';
		System.out.println(ch);//single character
		boolean Value=true;
		boolean value2=false;
		System.out.println("boolean value  " +Value);
		System.out.println("boolean value >....." +value2);
		
		long data=151641031L;//use L either upper case or lower case
		System.out.println("the value of long data types : "+ data);
		float f=2662032.2f;//use literals "f" at the end of data types
		System.out.println("the value in decimal fromat  "+ f);
		
		String s="Welcome";//string is a collection of multiple characters................3
		System.out.println("string is a collection of multiple characters  : "+ s);
		 double d=16169.5164;
		 System.out.println("this variable is in Double data type............"+ d);
		
		 final int m=12;//can't be reinitialized
		 System.out.println("the final value is >>>>>> "+m);
		 
		
		

		
		


	}

}

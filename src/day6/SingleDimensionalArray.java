package day6;
/*
 * 1>Declare an Array
 * 2>Add values into Array
 * 3>Find Size Of An Array
 * 4>Read Single Value From An Array
 * 5>Read Multiple Values of An Array
 */
public class SingleDimensionalArray {
	public static void main(String[] args) {
		//declaring Array
		//Approach 1
		/*	 int a[] =new int [5];
		 a[0]=100;
		 a[1]=200;
		 a[2]=300;
		 a[3]=400;
		 a[4]=500;
		 */
		//Approach 2
		int a[] = {100,200,300,400,500,600};//it will allocate more number of location in adding values
		//find length of Array
		System.out.println("Length Of An Array  ....." +a.length);
	/*	//read single value from an Array
		System.out.println(a[4]);// here 4 is Index
		//reading All the Values from Array
		//Normal for Loop
		for(int i=0;i<=a.length-1;i++) //i<=4 i<5 i<a.length-1 i<a.length
		{
         System.out.println(a[i]);// 100 200 300 400 500
		}  */
		
		//enhanced for Loop / for... each Loop
		for (int x:a) {
			System.out.println(x);
		}
	}

}

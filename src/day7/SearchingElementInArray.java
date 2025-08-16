package day7;
/*
 * Search the element is present in Array or not --Linear Search
 */
public class SearchingElementInArray {
	public static void main(String[] args) {
		int a []= {10,20,30,40,50};
		int search_Element=30;
		//Approach 1--- using Normal For Loop
		for (int i=0; i<a.length;i++)
		{
			if( a[i]==search_Element)
			{
				System.out.println("Element found");
				break;
			}
			//here ..imemediately we will not say that the elemnt in not found
			//first we need to check all the elements inside an Array.. than We will use 
			//Else Statement.
			//if the elemnt is not matching .....
			else
			{
				System.out.println("Element Not Found");
			}
		}
	}   // 
 }

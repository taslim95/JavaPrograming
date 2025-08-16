package Practice;

public class TryCatch {
	public static void main(String[] args) {
		try
		{
			//int a=1/0;
			int a1 [] =new int[3];
			a1[0]=0;
			a1[1]=0;
			a1[2]=0;
			a1[3]=0;
			a1[4]=0;
		}
		catch(ArithmeticException a)
		{
			System.out.println("Exception Handles");
		}
		catch(ArrayIndexOutOfBoundsException e)
		{
			System.out.println("Array Index Out Of Bond Exception");
		}

	}

}

package day3;

public class incrementOpeartor {
public static void main(String[] args) {
	//++ is called increment Operator
	//case 1
	int a=10;
	System.out.println(a);//10
	a++; //a=a+1;
	System.out.println(a);//11
	//case 2
	int b=10;
	int res=b++;
	System.out.println(res);
	System.out.println(b);//post increment
	//pre increment
	int c=10;
	int result=++c;
	System.out.println(c);//post increment
	

}
}

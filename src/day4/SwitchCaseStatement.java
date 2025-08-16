package day4;

public class SwitchCaseStatement {
	/*
	 * it reduces the line of codes
	 */
	public static void main(String[] args) {
		int weekno=10;
		switch(weekno)
		{
		case 1:System.out.println("Sunday");
		break;
		case 2:System.out.println("Monday");
		break;
		case 3:System.out.println("tuesday");
		break;
		case 4:System.out.println("wednesday");
		break;
		case 5:System.out.println("thursday");
		break;
		case 6:System.out.println("friday");
		break;
		case 7:System.out.println("saturday");
		break;
		default :System.out.println("Invalid Week number");
		}
	}
}
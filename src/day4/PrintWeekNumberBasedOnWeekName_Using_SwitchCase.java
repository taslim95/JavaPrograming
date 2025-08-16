package day4;
import java.util.Scanner;
public class PrintWeekNumberBasedOnWeekName_Using_SwitchCase {

	public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.print("Enter week name (e.g., Monday, Tuesday): ");
        String weekName = scanner.nextLine().toLowerCase(); // Convert to lowercase for case insensitivity
        
        int weekNumber;
        
        switch (weekName) {
            case "monday":
                weekNumber = 1;
                break;
            case "tuesday":
                weekNumber = 2;
                break;
            case "wednesday":
                weekNumber = 3;
                break;
            case "thursday":
                weekNumber = 4;
                break;
            case "friday":
                weekNumber = 5;
                break;
            case "saturday":
                weekNumber = 6;
                break;
            case "sunday":
                weekNumber = 7;
                break;
            default:
                weekNumber = -1; // Invalid input
        }

        if (weekNumber == -1) {
            System.out.println("Invalid week name! Please enter a valid day.");
        } else {
            System.out.println("The week number for " + weekName + " is: " + weekNumber);
        }
        
        scanner.close();
    }
	}



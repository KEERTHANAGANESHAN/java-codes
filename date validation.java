import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a date: ");
        int date = sc.nextInt();

        System.out.print("Enter a month: ");
        int month = sc.nextInt();

        System.out.print("Enter a year: ");
        int year = sc.nextInt(); 
        
        if (month < 1 || month > 12) {
            System.out.println("Invalid month");
            return;
        }
        boolean isLeapYear = false;
        if ((year % 4 == 0 && year % 100 != 0) || (year % 400 == 0)) {
            isLeapYear = true;
            System.out.println(year + " is a leap year.");
        } else {
            System.out.println(year + " is NOT a leap year.");
        }

        int Days;
        switch (month) {
            case 1: case 3: case 5: case 7: case 8: case 10: case 12:
                Days = 31;
                break;
            case 4: case 6: case 9: case 11:
                Days = 30;
                break;
            case 2:
                Days = isLeapYear ? 29 : 28;
                break;
            default:
                Days = 0; 
        } 
        
        if (date < 1 || date > Days) {
            System.out.println("Invalid date for the given month and year");
        } else {
            System.out.println("The date " + date + "/" + month + "/" + year + " is valid.");
        }

    }
}

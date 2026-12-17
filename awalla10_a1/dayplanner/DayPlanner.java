/**
 * Assignment 1 
 * Due: october 21 2026
 * Student ID: 1394030, Arianna Wallace
 */
package dayplanner;
import java.util.*;

public class DayPlanner {
    /*//printing function
    public static void printAllActivities() {

        System.out.println("\n=== HOME ACTIVITIES ===");

        if (homeCount == 0) {
            System.out.println("No home activities.");
        } else {
            for (int i = 0; i < homeCount; i++) {
                System.out.println(homeList[i]);
                System.out.println();
            }
        }

        System.out.println("\n=== SCHOOL ACTIVITIES ===");

        if (schoolCount == 0) {
            System.out.println("No school activities.");
        } else {
            for (int i = 0; i < schoolCount; i++) {
                System.out.println(schoolList[i]);
                System.out.println();
            }
        }

        System.out.println("\n=== OTHER ACTIVITIES ===");

        if (otherCount == 0) {
            System.out.println("No other activities.");
        } else {
            for (int i = 0; i < otherCount; i++) {
                System.out.println(otherList[i]);
                System.out.println();
            }
        }
        
        System.out.println();
    }*/
    public static final int MAX_SIZE = 100;
    // Three fixed-size arrays
        static Homeactivity[] homeList = new Homeactivity[MAX_SIZE];
         static int homeCount = 0;
         static Schoolactivity[] schoolList = new Schoolactivity[MAX_SIZE];
         static int schoolCount = 0;
         static Otheractivity[] otherList = new Otheractivity[MAX_SIZE];
         static int otherCount = 0;
    /*<--Add Functions-->*/
    public static void addActivity() {
            Scanner input = new Scanner(System.in);
            System.out.println("Enter activity type (home, school, other): ");
            String type = input.nextLine().trim().toLowerCase();
            // 1. Check array capacity before asking for more information
            if (type.equals("home") && homeCount >= MAX_SIZE) {
                System.out.println("Home activities list is full. Cannot add.");
                return;
            } else if (type.equals("school") && schoolCount >= MAX_SIZE) {
                System.out.println("School activities list is full. Cannot add.");
                return;
            } else if (type.equals("other") && otherCount >= MAX_SIZE) {
                System.out.println("Other activities list is full. Cannot add.");
                return;
            } else if (!type.equals("home") && !type.equals("school") && !type.equals("other")) {
                System.out.println("Invalid type. Must be home, school, or other.");
                return;
            }
            // 2. Title
            System.out.print("Enter title: ");
            String title = input.nextLine().trim();
            if (title.isEmpty()) {
                System.out.println("Title cannot be empty.");
                return;
            }
            // 3. Starting Time
            System.out.println("Enter starting time (year month day hour minute):");
            int sYear = input.nextInt();
            int sMonth = input.nextInt();
            int sDay = input.nextInt();
            int sHour = input.nextInt();
            int sMin = input.nextInt();
            input.nextLine(); // consume newline
            if (!Time.isValid(sYear, sMonth, sDay, sHour, sMin)) {
                System.out.println("Invalid starting time values.");
                return;
            }
            Time startTime = new Time(sYear, sMonth, sDay, sHour, sMin);
            // 4. Ending Time
            System.out.println("Enter ending time (year month day hour minute):");
            int eYear = input.nextInt();
            int eMonth = input.nextInt();
            int eDay = input.nextInt();
            int eHour = input.nextInt();
            int eMin = input.nextInt();
            input.nextLine(); // consume newline
            if (!Time.isValid(eYear, eMonth, eDay, eHour, eMin)) {
                System.out.println("Invalid ending time values.");
                return;
            }
            Time endTime = new Time(eYear, eMonth, eDay, eHour, eMin);
            if (startTime.compareTo(endTime) >= 0) {
                System.out.println("Error: Starting time must be strictly before ending time.");
                return;
            }
            // 5. Location (only for "other")
            String location = "";
            if (type.equals("other")) {
                System.out.print("Enter location: ");
                location = input.nextLine().trim();
                if (location.isEmpty()) {
                    System.out.println("Location cannot be empty for other activity.");
                    return;
                }
            }
            // 6. Comment (optional)
            System.out.print("Enter comment (optional, press Enter to skip): ");
            String comment = input.nextLine().trim();
            // 7. Insert into appropriate array
            if (type.equals("home")) {
                homeList[homeCount++] = new Homeactivity(title, startTime, endTime, comment);
            } else if (type.equals("school")) {
                schoolList[schoolCount++] = new Schoolactivity(title, startTime, endTime, comment);
            } else if (type.equals("other")) {
                otherList[otherCount++] = new Otheractivity(title, startTime, endTime, comment, location);
            }
            System.out.println("Activity added successfully!");
        }
    /*<--search Functions-->*/
    
    
    public static void main(String[] args) {
        //intialize variables
        int option = 0;

        //set up scanner
        Scanner input = new Scanner(System.in);

        do {

            System.out.println("Welcome to the Day Planner");
            System.out.println("Please select an option from the menu below:");
            System.out.println("1. Add");
            System.out.println("2. Search");
            System.out.println("3. Exit");

            option=input.nextInt();
            input.nextLine();

            if (option == 1){
                System.out.println("You have selected to add");
                addActivity();
            }
            else if (option == 2){
                System.out.println("You have selected to search");
                
            }
            else if (option == 3){
                System.out.println("Exiting Program");
            }
            else{
                System.out.println("Invalid input, please try again.");
            }

        } while (option != 3);
    }
}

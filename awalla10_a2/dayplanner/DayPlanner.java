/**
 * Assignment 2
 * Due: november 11 2026
 * Student ID: 1394030, Arianna Wallace
 */
package dayplanner;
import java.io.*;
import java.util.*;

public class DayPlanner {
    private static ArrayList<Activity> activities = new ArrayList<Activity>();
    private static HashMap<String, ArrayList<Integer>> titleIndex = new HashMap<String, ArrayList<Integer>>();

    /**
    * Save File Function
    * purpose: saves the current activites
    */
    public static void saveActivities(String filename, ArrayList<Activity> list) {
            if (filename == null || filename.trim().isEmpty()) {
                System.out.println("No filename specified. Cannot save.");
                return;
            }
            try (PrintWriter writer = new PrintWriter(new FileWriter(filename))) {
                for (Activity act : list) {
                    String type = "";
                    if (act instanceof Homeactivity) {
                        type = "home";
                    } else if (act instanceof Schoolactivity) {
                        type = "school";
                    } else if (act instanceof Otheractivity) {
                        type = "other";
                    }
                    String startTimeStr = act.getStartingTime().toString().replace(", ", ",");
                    String endTimeStr = act.getEndingTime().toString().replace(", ", ",");
                    writer.println("type = \"" + type + "\"");
                    writer.println("title = \"" + act.getTitle() + "\"");
                    writer.println("start = \"" + startTimeStr + "\"");
                    writer.println("end = \"" + endTimeStr + "\"");
                    if (act.getComment() != null && !act.getComment().trim().isEmpty()) {
                        writer.println("comment = \"" + act.getComment() + "\"");
                    }
                    if (act instanceof Otheractivity) {
                        Otheractivity other = (Otheractivity) act;
                        writer.println("location = \"" + other.getLocation() + "\"");
                    }
                    writer.println(); // Blank line separating activities
                }
                System.out.println("Activities saved successfully to " + filename);
                } catch (IOException e) {
                    System.out.println("Error saving activities: " + e.getMessage());
                }
        }

    /**
     * Load File Function
     * purpose: loads the activites from an exsiting file (or creates a new one) and parses them into the array
     * includes two helper functions:
     *      parseTime (turns the time into proper formated string), 
     *      and addLoadedActivity (adds the activity to the proper class type)
    */
    //func to create data formate, helper func
    private static Time parseTime(String timeStr) {
        if (timeStr == null || timeStr.trim().isEmpty()) {
            return null;
        }
        try {
            String[] parts = timeStr.trim().split(",");
            if (parts.length != 2) return null;
            String[] dateParts = parts[0].trim().split("/");
            String[] timeParts = parts[1].trim().split(":");
            if (dateParts.length != 3 || timeParts.length != 2) return null;
            int year = Integer.parseInt(dateParts[0].trim());
            int month = Integer.parseInt(dateParts[1].trim());
            int day = Integer.parseInt(dateParts[2].trim());
            int hour = Integer.parseInt(timeParts[0].trim());
            int min = Integer.parseInt(timeParts[1].trim());
            if (!Time.isValid(year, month, day, hour, min)) {
                return null;
            }
            return new Time(year, month, day, hour, min);
        } catch (Exception e) {
            return null;
        }
    }
    //add activity from file, helper func
    public static void addLoadedActivity(String type, String title, Time start, Time end, String comment, String location, ArrayList<Activity> list) {
        if (type == null || type.isEmpty() || title == null || title.isEmpty() || start == null || end == null) {
            return;
        }
        if (type.equalsIgnoreCase("home")) {
            list.add(new Homeactivity(title, start, end, comment));
        } else if (type.equalsIgnoreCase("school")) {
            list.add(new Schoolactivity(title, start, end, comment));
        } else if (type.equalsIgnoreCase("other")) {
            list.add(new Otheractivity(title, start, end, comment, location));
        }
    }
    //load from the file
    public static void loadActivities(String filename, ArrayList<Activity> list) {
        if (filename == null || filename.trim().isEmpty()) {
            return;
        }
        File file = new File(filename);
        if (!file.exists()) {
            System.out.println("Input file \"" + filename + "\" not found. Starting with empty planner.");
            return;
        }
        try (Scanner fileScanner = new Scanner(file)) {
            String curType = "";
            String curTitle = "";
            Time curStart = null;
            Time curEnd = null;
            String curComment = "";
            String curLocation = "";
            while (fileScanner.hasNextLine()) {
                String line = fileScanner.nextLine().trim();
                if (line.isEmpty()) {
                    continue;
                }
                String[] parts = line.split("=", 2);
                if (parts.length < 2) {
                    continue;
                }
                String key = parts[0].trim().toLowerCase();
                String val = parts[1].trim();
                // Strip surrounding quotes: "..." or fancy quotes “...”
                if ((val.startsWith("\"") && val.endsWith("\"")) || (val.startsWith("“") && val.endsWith("”"))) {
                    if (val.length() >= 2) {
                        val = val.substring(1, val.length() - 1);
                    }
                }
                if (key.equals("type")) {
                    // If a previous activity was already in progress, save it first
                    if (!curType.isEmpty()) {
                        addLoadedActivity(curType, curTitle, curStart, curEnd, curComment, curLocation, list);
                        curTitle = "";
                        curStart = null;
                        curEnd = null;
                        curComment = "";
                        curLocation = "";
                    }
                    curType = val.toLowerCase();
                    } else if (key.equals("title")) {
                        curTitle = val;
                    } else if (key.equals("start")) {
                        curStart = parseTime(val);
                    } else if (key.equals("end")) {
                        curEnd = parseTime(val);
                    } else if (key.equals("comment")) {
                        curComment = val;
                    } else if (key.equals("location")) {
                        curLocation = val;
                    }
                }
                rebuildTitleIndex();

                // Commit the last activity in the file
                if (!curType.isEmpty()) {
                    addLoadedActivity(curType, curTitle, curStart, curEnd, curComment, curLocation, list);
                }
                System.out.println("Successfully loaded " + list.size() + " activities from " + filename);
        } catch (Exception e) {
            System.out.println("Error loading activities: " + e.getMessage());
        }
    }

    /* 
    //printing function
    public static void printAllActivities() {
        if (activities.isEmpty()) {
            System.out.println("No activities scheduled.");
            return;
        }
        for (Activity act : activities) {
            // 1. Determine activity type
            String type = "";
            if (act instanceof Homeactivity) {
                type = "home";
            } else if (act instanceof Schoolactivity) {
                type = "school";
            } else if (act instanceof Otheractivity) {
                type = "other";
            }
            // 2. Format start & end times (removes extra space after comma to match "YYYY/M/D,H:MM")
            String startTimeStr = act.getStartingTime().toString().replace(", ", ",");
            String endTimeStr = act.getEndingTime().toString().replace(", ", ",");
            // 3. Print fields in the required format
            System.out.println("type = \"" + type + "\"");
            System.out.println("title = \"" + act.getTitle() + "\"");
            System.out.println("start = \"" + startTimeStr + "\"");
            System.out.println("end = \"" + endTimeStr + "\"");
            // Print comment if present
            if (act.getComment() != null && !act.getComment().trim().isEmpty()) {
                System.out.println("comment = \"" + act.getComment() + "\"");
            }
            // Print location only for "other" activity
            if (act instanceof Otheractivity) {
                Otheractivity other = (Otheractivity) act;
                System.out.println("location = \"" + other.getLocation() + "\"");
            }
            // Empty line between activities
            System.out.println();
        }
    }*/
    
    /**
     * Add activity function
     * purpose: adds the activity and realated fields into the array list
    */
    public static void addActivity() {
            Scanner input = new Scanner(System.in);
            System.out.println("Enter activity type (home, school, other): ");
            String type = input.nextLine().trim().toLowerCase();
            
            // Validate type
            if (!type.equals("home") && !type.equals("school") && !type.equals("other")) {
                System.out.println("Invalid type. Must be home, school, or other.");
                return;
            }

            // Title
            System.out.print("Enter title: ");
            String title = input.nextLine().trim();
            if (title.isEmpty()) {
                System.out.println("Title cannot be empty.");
                return;
            }


            // Starting Time
            System.out.print("Enter starting time (e.g. 2026/11/05, 3:40): ");
            String sTimeStr = input.nextLine().trim();
            Time startTime = parseTime(sTimeStr);
            if (startTime == null) {
                System.out.println("Invalid starting time format or values.");
                return;
            }
            
            //Ending Time
            System.out.print("Enter ending time (e.g. 2026/11/05, 4:40): ");
            String eTimeStr = input.nextLine().trim();
            Time endTime = parseTime(eTimeStr);
            if (endTime == null) {
                System.out.println("Invalid ending time format or values.");
                return;
            }
            if (startTime.compareTo(endTime) >= 0) {
                System.out.println("Error: Starting time must be strictly before ending time.");
                return;
            }

            //Location (only for "other")
            String location = "";
            if (type.equals("other")) {
                System.out.print("Enter location: ");
                location = input.nextLine().trim();
                if (location.isEmpty()) {
                    System.out.println("Location cannot be empty for other activity.");
                    return;
                }
            }

            // Comment (optional)
            System.out.print("Enter comment (optional, press Enter to skip): ");
            String comment = input.nextLine().trim();
            //insert into arraylist
            if (type.equals("home")) {
                activities.add(new Homeactivity(title, startTime, endTime, comment));
            } else if (type.equals("school")) {
                activities.add(new Schoolactivity(title, startTime, endTime, comment));
            } else if (type.equals("other")) {
                activities.add(new Otheractivity(title, startTime, endTime, comment, location));
            }

            indexActivity(title, activities.size() - 1);
            System.out.println("Activity added successfully!");
    }
    
    /**
     * Helper to tokenize a title into lowercase words and add position to titleIndex
     */
    public static void indexActivity(String title, int pos) {
        if (title == null || title.trim().isEmpty()) {
            return;
        }
        // Split by whitespace
        String[] words = title.trim().toLowerCase().split("\\s+");
        HashSet<String> seenWords = new HashSet<String>();
        for (String w : words) {
            // Remove surrounding punctuation (e.g., "java," -> "java")
            String cleanWord = w.replaceAll("^[^a-zA-Z0-9]+|[^a-zA-Z0-9]+$", "");
            if (cleanWord.isEmpty() || seenWords.contains(cleanWord)) {
                continue;
            }
            seenWords.add(cleanWord);
            if (!titleIndex.containsKey(cleanWord)) {
                titleIndex.put(cleanWord, new ArrayList<Integer>());
            }
            titleIndex.get(cleanWord).add(pos);
        }
    }
    /**
     * Rebuilds the titleIndex from the current activities list.
     * Ensures the index is always synced after loading from a file.
     */
    public static void rebuildTitleIndex() {
        titleIndex.clear();
        for (int i = 0; i < activities.size(); i++) {
            indexActivity(activities.get(i).getTitle(), i);
        }
    }
    /**
     * Search Function
     * purpose: given filters of activity type, keyword, times
     *          depending if it has 1 out of 3, none out of 3, 3 out of 3, 2 out of 3
     *          it searches the appropreate field of the array
     */
    public static void searchActivity(){
        Scanner input = new Scanner(System.in);

        if (titleIndex.isEmpty() && !activities.isEmpty()) {
            rebuildTitleIndex();
        }        

        System.out.println("\n--- Search Activities ---");

        // Activity Type Filter
        String typeFilter = "";
        while (true) {
            System.out.print("Enter activity type (home, school, other, or press Enter to skip): ");
            typeFilter = input.nextLine().trim().toLowerCase();
            if (typeFilter.isEmpty() || typeFilter.equals("home") || typeFilter.equals("school") || typeFilter.equals("other")) {
                break;
            }
            System.out.println("Invalid type. Please enter home, school, other, or leave blank.");
        }

        // Title Keywords Filter
        System.out.print("Enter title keywords (or press Enter to skip): ");
        String keywordInput = input.nextLine().trim();

        // Time Period Filter 
        System.out.println("Enter time period (e.g. \"2026/9/12, 6:00 - 2026/9/22, 11:59\", \"2026/9/12, 6:00 - \", \" - 2026/9/22, 11:59\", or Enter to skip):");
        String timePeriodInput = input.nextLine().trim();
        Time startRange = null;
        Time endRange = null;
        if (!timePeriodInput.isEmpty()) {
            if (timePeriodInput.contains("-") || timePeriodInput.contains("-")) {
                String[] parts = timePeriodInput.split("[-]", 2);
                String startPart = parts[0].trim();
                String endPart = (parts.length > 1) ? parts[1].trim() : "";
                if (!startPart.isEmpty()) {
                    startRange = parseTime(startPart);
                    if (startRange == null) {
                        System.out.println("Warning: Invalid start time format. Start range ignored.");
                    }
                }
                if (!endPart.isEmpty()) {
                    endRange = parseTime(endPart);
                    if (endRange == null) {
                        System.out.println("Warning: Invalid end time format. End range ignored.");
                    }
                }
            } else {
                // If user entered only a single time without dash
                startRange = parseTime(timePeriodInput);
            }
        }
        // Determine Candidate Indices using HashMap
        ArrayList<Integer> candidateIndices = new ArrayList<Integer>();
        if (!keywordInput.isEmpty()) {
            String[] keywords = keywordInput.toLowerCase().split("\\s+");
            boolean firstKeyword = true;
            for (String kw : keywords) {
                String cleanKw = kw.replaceAll("^[^a-zA-Z0-9]+|[^a-zA-Z0-9]+$", "");
                if (cleanKw.isEmpty()) continue;
                if (!titleIndex.containsKey(cleanKw)) {
                    // Keyword does not exist in any activity title -> intersection is empty
                    candidateIndices.clear();
                    firstKeyword = false;
                    break;
                }
                ArrayList<Integer> posList = titleIndex.get(cleanKw);
                if (firstKeyword) {
                    candidateIndices.addAll(posList);
                    firstKeyword = false;
                } else {
                    // Retain intersection of matched positions
                    candidateIndices.retainAll(posList);
                }
                if (candidateIndices.isEmpty()) {
                    break;
                }
            }
        } else {
            //If no title keywords specified, search all activities sequentially
            for (int i = 0; i < activities.size(); i++) {
                candidateIndices.add(i);
            }
        }
        // Filter Candidates by Type and Time Period
        int matchCount = 0;
        System.out.println("\n=== Search Results ===");
        for (int index : candidateIndices) {
            if (index < 0 || index >= activities.size()) continue;
            Activity act = activities.get(index);
            // Check Activity Type
            if (!typeFilter.isEmpty()) {
                if (typeFilter.equals("home") && !(act instanceof Homeactivity)) continue;
                if (typeFilter.equals("school") && !(act instanceof Schoolactivity)) continue;
                if (typeFilter.equals("other") && !(act instanceof Otheractivity)) continue;
            }
            // Check Time Period (cases: open start, open end, or bounded range)
            if (startRange != null && act.getStartingTime().compareTo(startRange) < 0) {
                continue;
            }
            if (endRange != null && act.getEndingTime().compareTo(endRange) > 0) {
                continue;
            }
            // If it matched all criteria, display it
            System.out.println(act);
            System.out.println();
            matchCount++;
        }
        if (matchCount == 0) {
            System.out.println("No matching activities found.");
        } else {
            System.out.println("Total matched activities: " + matchCount);
        }
    }
    
    /**
     * Main menu function
     */
    public static void main(String[] args) {
        //get file
        String filename = "";
        if (args.length > 0) {
            filename = args[0];
            loadActivities(filename, activities);
        } else {
            System.out.println("Warning: No filename specified on the command line.");
        }

        //intialize variables
        boolean running = true;

        //set up scanner
        Scanner input = new Scanner(System.in);


        do {
            System.out.println("Welcome to the Day Planner");
            System.out.println("Please select an option from the menu below:");
            System.out.println("1. Add");
            System.out.println("2. Search");
            System.out.println("3. Quit");

            String option = input.nextLine().trim().toLowerCase();

            if (option.equals("add") || option.equals("a") || option.equals("1")){
                System.out.println("You have selected to add");
                addActivity();
            }
            else if (option.equals("search") || option.equals("s") || option.equals("2")){
                System.out.println("You have selected to search");
                searchActivity();
                
            }
            else if (option.equals("quit") || option.equals("q") || option.equals("3")){
                System.out.println("Exiting Program");
                saveActivities(filename, activities);
                running = false;
            }
            else{
                System.out.println("Invalid input, please try again.");
            }

        } while (running);
    }
}

/**
 * Assignment 2 
 * Due: november 11 2026
 * Student ID: 1394030, Arianna Wallace
 */

1. General Problem
    -purpose is to create a program to manage daily activities 
    -the user can add three different kinds of activities, which are 
     part of one master arraylist (activities) that extends to the 
     other classes, which include home, school and other
    -all activities have a title, starting time, ending time, and comment 
    -other activities includes a location
    -the program uses a text based menu to control the system

2. assumptions
    -menu uses numbers and the option words as way to select options
    -dates are integer, titles/comments/locations are strings
    -the order of start and end times goes : year/month/day, hour:minute
    
2. limmitations
    -no activities can be deleted or edited
    

3. build and test guide
    -use command 'javac dayplanner/*.java' to compile the program 
    -then run by using command 'java dayplanner.DayPlanner filename.txt'
    -to run javadoc : 'javadoc -d javadoc dayplanner/*.java'
    Once program is running:
    1. choose an option from the menu (1-3)
    2. enter the proper information when prompted
    3. choose option 3 to exit

4. test plan
    Menu:
    -use vaild option:
        - "add", "Add", "ADD", "a", "A", and "1" -> Successfully executes addActivity.
        - "search", "Search", "SEARCH", "s", "S", and "2" -> Successfully executes searchActivity.
        - "quit", "Quit", "QUIT", "q", "Q", and "3" -> Saves activities to file and terminates program.
    -use invaild option:
        - words like "bye", "exit", "create" etc 
        - negitive numbers
        - symbols, empty input
    -check correct message printed out
    File:
    -file not existing:
        - program creates a empty file with the provided name
        - if file not given on command line, program continues but doesnt save anything
    -file exists:
        - program parses the records and loads them into the array, hashmap index is synced
    -saving file:
        - vaildates all original/loaded activities and newly added activities
        - writen to file in the proper output format
    Activity:
    - vaild type: home, school, other and there various type castings (such as "Home", or "OTHER")
    - invaild: includes numbers, words other then the 3 listed (program rejects input and displays message)
    Title:
    - vaild: non-empty, could be one word, multiple, numbers etc
    - invaild: empty strings, program displays warning 
    Time:
    - vaild: to be inputed in the form "YYYY/M/D, H:MM"
    - invaild: year is negitive
               month is negitive or grater then 12
               day is negitive or greater the 31/30
               for febuary: is day is proper for leap year or not
               hour is negitive or greater then 23
               minute is negitive or grater then 59
    - time comparasion:
                Start time strictly before end time -> Accepted
                Start time equal to end time -> Rejected with error
                Start time after end time -> Rejected with error
    location:
        - valid non-empty location string -> Accepted
        - invalid empty or whitespace-only string -> Rejected with error
        - verified that "home" and "school" activities do not prompt for or require a location
    comment:
        - valid comment provided -> Stored properly
        - optional blank comment (user presses Enter) -> Handled cleanly without errors

    search:
        - case insesitive: java,Java,JAVA are all the same
        - keyword matches are found by the hashmap
        - order of multiple keywords dont matter
        - if no keyword matches (or is given) the program defaults to a linear search pattern
        - one keyword exists but the second doesnt ---> returns no match 
        - both keywords exists but not in the same Activity ---> returns no match
    -activity filter:
        - set to home --> searches homeactivity only
        - set to school --> searches schoolactivity only
        - set to other --> searches otheractivity only
    -time filter:
        - filter left empty --> searches all times 
        - filter is given both start and end time --> finds matches inbetween those two times
        - filter is given only start time --> searches activities after that time
        - filter is given only end time --> searches activities before that time
    

5. possible improvements
    -have activities able to be edited and deleted
    -better error handling and more robust program

    



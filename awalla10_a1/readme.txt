/**
 * Assignment 1 
 * Due: october 21 2026
 * Student ID: 1394030, Arianna Wallace
 */

1. General Problem
    -purpose is to create a program to manage daily activities 
    -the user can add three different kinds of activities (which all have there own separate array) which include home, school and other
    -all activities have a title, starting time, ending time, and comment 
    -other activities includes a location
    -the program uses a text based menu to control the system

2. assumptions
    -menu uses numbers as way to select options
    -dates are integer, titles/comments/locations are strings
    -the order of start and end times goes : year,month,day,hour,minute
    
2. limmitations
    -the search function does not exist (cant search for keywords)
    -the arrays have a max(set as a constant)
    -no activities can be deleted or edited
    -data is not save or writen upon exit of system

3. build and test guide
    -use command 'javac dayplanner/*.java' to compile the program 
    -then run by using command 'java dayplanner.DayPlanner'
    -to run javadoc : 'javadoc -d javadoc dayplanner/*.java'
    Once program is running:
    1. choose an option from the menu (1-3)
    2. enter the proper information when prompted
    3. choose option 3 to exit

4. test plan
    Menu:
    -use vaild option (1-3)
    -use invaild option (X > 3)
    -check correct message printed out
    Activity:
    -add one of each proper activities (home,school,other)
    -try with an invaild type
    Time:
    -enter both vaild and invaild year,month,day,hour,minute
    -to test range : enter a starting time before the ending time, 
                     enter a starting time equal to the ending time, 
                     enter a starting time after the ending time
    -Print arrays to make sure information is entered correctly
    -add an activity when array is full

5. possible improvements
    -a working search function
    -have activities able to be edited
    -allow program to save to files
    -better error handling and more robust program
    



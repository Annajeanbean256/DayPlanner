/**
 * Assignment 3
 * Due: dec 4 2026
 * Student ID: 1394030, Arianna Wallace
 */

1. General Problem
    -purpose is to create a program to manage daily activities 
    -the user can add three different kinds of activities, which are 
     part of one master arraylist (activities) that extends to the 
     other classes, which include home, school and other
    -all activities have a title, starting time, ending time, and comment 
    -other activities includes a location
    -the program uses a graphical user interface to control the system

2. assumptions
    -options are selected via a dropdown menu
    -dates are integer, titles/comments/locations are strings
    -the order of start and end times goes : year/month/day, hour:minute
    -invaild items throw an exception and output a message
    
2. limmitations
    -no activities can be deleted or edited
    

3. build and test guide
    -use command 'javac dayplanner/*.java' to compile the program 
    -then run by using command 'java dayplanner.DayPlanner filename.txt'
    -to run javadoc : 'javadoc -d javadoc dayplanner/*.java'
    Once program is running:
    1. choose an option from the dropdown
    2. enter the proper information when prompted
    3. choose quit from the option dropdown to exit or click 'X' on GUI window

4. test plan
    Run the compiled program with a filename, for example:
        java dayplanner.DayPlanner test-activities.txt
    The GUI uses dropdowns and buttons; it does not accept typed menu commands.
    The DayPlanner$1.class through DayPlanner$4.class files are generated GUI
    listener/renderer classes. Test them through the GUI, not as separate programs.

    GUI navigation:
    - Select Add, Search, or Defualt from the main dropdown and verify the
      corresponding screen appears.
    - Select Add, then Reset; verify all add fields and the result message clear.
    - Select Search, then Reset; verify the search fields clear and the type
      filter returns to blank (all types).
    - Select Quit or close the window; verify the activities are saved when a
      filename was supplied.

    Add activities:
    - Add one valid home, school, and other activity. Use a title, start and end
      times in "YYYY/M/D, H:MM" format, and a comment. Give the other activity
      a non-empty location. Verify the success message and search for each item.
    - Verify the location field is disabled and cleared for home/school, and
      enabled for other. Blank comments are allowed.
    - Try an empty/whitespace title, an invalid time string or number, an
      impossible date, and an empty/whitespace location for an other activity.
      Verify an error is displayed; correct the values and submit again.
    - Try start time equal to or later than end time; verify it is rejected.
      A valid start time must be strictly earlier than the end time.

    Class invariants and exceptions (test through constructors/mutators):
    - Verify Time rejects invalid dates and times, including year below 1,
      invalid month/day (including leap-year February), hour outside 0-23, and
      minute outside 0-59, with PlannerIllegalArgumentException.
    - Verify Activity rejects an empty title, null times, or a start time that
      is not before the end time. Verify setTitle, setStartingTime, and
      setEndingTime reject values that violate those invariants.
    - Verify Otheractivity rejects an empty location in its constructor and
      setLocation method.
    - Verify Time.compareTo orders earlier/equal/later times and throws
      PlannerNullPointerException for null and PlannerClassCastException for
      an object that is not a Time.

    Search:
    - Add activities with distinct titles, then verify keyword matching ignores
      case and that multiple keywords match only when all occur in the same
      activity. An empty keyword searches all activities.
    - Select blank, home, school, and other type filters; verify results include
      all types or only the selected type, respectively.
    - Test both time bounds; matching activities must start at/after the start
      bound and end at/before the end bound. With only a start bound, activities
      starting before it are excluded; with only an end bound, activities
      ending after it are excluded. Verify an invalid time or a start bound
      equal to/after the end bound shows an error, then correct the input.
    - Search for a missing keyword or non-matching filter; verify no matches
      are reported.

    File loading and saving:
    - Start with a valid file containing type, title, start, end, optional
      comment, and location for other activities. Verify records load and can
      be found by search.
    - Start with a missing filename; verify the planner starts empty and that
      the file is written when quitting or closing the window.
    - Include malformed times or invalid activity records; verify invalid
      records are skipped and a valid record can still load.
    - Start without a command-line filename; verify the warning appears and
      saving reports that no filename was specified.
    

5. possible improvements
    -have activities able to be edited and deleted
    -look of GUI interface

    



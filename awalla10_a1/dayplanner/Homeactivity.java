/**
 * Assignment 1 
 * Due: october 21 2026
 * Student ID: 1394030, Arianna Wallace
 */
package dayplanner;

public class Homeactivity {
    private String title;
    private Time startingTime;
    private Time endingTime;
    private String comment;

    /**
     * Constructor - home activity 
     * sets and initializes the variables for a home activity
     */
    public Homeactivity(String title,Time startTime,Time endTime,String comment){
        this.title = title;
        this.startingTime = startTime;
        this.endingTime = endTime;
        this.comment = comment;
    }

    public String toString() {
        return "Title: " + title +
            "\nStart: " + startingTime +
            "\nEnd: " + endingTime +
            "\nComment: " + comment;
    }

    
}
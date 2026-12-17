/**
 * Assignment 1 
 * Due: october 21 2026
 * Student ID: 1394030, Arianna Wallace
 */
package dayplanner;

public class Otheractivity {
    private String title;
    private Time startingTime;
    private Time endingTime;
    private String comment;
    private String location;

    /**
     * Constructor - other activity 
     * sets and initializes the variables for a home activity
     */
    public Otheractivity(String title,Time start,Time end,String comment,String location){
        this.title = title;
        this.startingTime = start;
        this.endingTime = end;
        this.comment = comment;
        this.location = location;
    }

   public String toString() {
    return "Title: " + title +
           "\nStart: " + startingTime +
           "\nEnd: " + endingTime +
           "\nLocation: " + location +
           "\nComment: " + comment;
}
}

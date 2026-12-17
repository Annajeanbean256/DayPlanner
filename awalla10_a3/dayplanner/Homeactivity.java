/**
 * Assignment 3
 * Due: december 4 2026
 * Student ID: 1394030, Arianna Wallace
 */
package dayplanner;

public class Homeactivity extends Activity{
    /**
     * Constructor - home activity 
     * sets and initializes the variables for a home activity
     * calls the superclass activity
     */
    public Homeactivity(String title,Time startTime,Time endTime,String comment){
        super(title, startTime, endTime, comment);
    }

    public Homeactivity(Homeactivity other) {
        super(other);
    }

    @Override
    public String getType() {
        return "home";
    }

    @Override
    public boolean equals(Object obj) {
        return super.equals(obj);
    }

    @Override
    public String toString() {
        return super.toString();
    }
}
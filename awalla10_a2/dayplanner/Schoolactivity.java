/**
 * Assignment 2
 * Due: november 11 2026
 * Student ID: 1394030, Arianna Wallace
 */
package dayplanner;

public class Schoolactivity extends Activity{
    /**
     * Constructor - school activity 
     * sets and initializes the variables for a home activity
     * calls the superclass activity
     */
    public Schoolactivity(String title, Time startTime, Time endTime, String comment){
        super(title, startTime, endTime, comment);

    }
    public Schoolactivity(Schoolactivity other) {
        super(other);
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

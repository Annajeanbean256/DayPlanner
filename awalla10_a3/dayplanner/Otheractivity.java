/**
 * Assignment 3
 * Due: december 4 2026
 * Student ID: 1394030, Arianna Wallace
 */
package dayplanner;

import java.util.Objects;

public class Otheractivity extends Activity{
    private String location;

    /**
     * Constructor - other activity 
     * sets and initializes the variables for a home activity
     * 
     */
    public Otheractivity(String title,Time start,Time end,String comment,String location){
        super(title, start, end, comment);

        if (location == null || location.trim().isEmpty()) {
            throw new PlannerIllegalArgumentException("Location cannot be empty for other activity.");
        }
        this.location = location.trim();
    }

    public Otheractivity(Otheractivity other) {
        super(other);
        if (other == null) {
            throw new PlannerIllegalArgumentException("Cannot copy a null Otheractivity.");
        }
        this.location = other.location;
    }

    //location setter and getters
    public String getLocation() {
        return location;
    }
    public void setLocation(String location) {
        if (location == null || location.trim().isEmpty()) {
            throw new PlannerIllegalArgumentException("Location cannot be empty for other activity.");
        }
        this.location = location.trim();
    }

    @Override
    public String getType() {
        return "other";
    }

    @Override
    public String toFileString() {
        return super.toFileString() + "\nlocation = \"" + location + "\"";
    }

    @Override
    public boolean equals(Object obj) {
        if (!super.equals(obj)) return false;
        if (getClass() != obj.getClass()) return false;
        Otheractivity other = (Otheractivity) obj;
        return Objects.equals(this.location, other.location);
    }
    @Override
    public String toString() {
        return super.toString() + "\nLocation: " + location;
    }

}

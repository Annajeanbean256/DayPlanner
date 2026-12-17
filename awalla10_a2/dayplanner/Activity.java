package dayplanner;
import java.util.Objects;
/**
 * 
 * Assignment 2
 * Due: november 11 2026
 * Student ID: 1394030, Arianna Wallace
 * 
 * Activity superclass
 */
public class Activity {
    private String title;
    private Time startingTime;
    private Time endingTime;
    private String comment;
    /**
     * Default constructor
     */
    public Activity() {
        this.title = "";
        this.startingTime = new Time();
        this.endingTime = new Time();
        this.comment = "";
    }
    /**
     * Full constructor
     */
    public Activity(String title, Time startingTime, Time endingTime, String comment) {
        if (title == null || title.trim().isEmpty()) {
            throw new IllegalArgumentException("Title cannot be empty.");
        }
        if (startingTime == null || endingTime == null) {
            throw new IllegalArgumentException("Starting time and ending time cannot be null.");
        }
        if (startingTime.compareTo(endingTime) >= 0) {
            throw new IllegalArgumentException("Starting time must be strictly before ending time.");
        }
        this.title = title.trim();
        this.startingTime = new Time(startingTime);
        this.endingTime = new Time(endingTime);
        this.comment = (comment == null) ? "" : comment.trim();
    }
    /**
     * Copy constructor
     */
    public Activity(Activity other) {
        if (other == null) {
            throw new IllegalArgumentException("Cannot copy a null Activity.");
        }
        this.title = other.title;
        this.startingTime = new Time(other.startingTime);
        this.endingTime = new Time(other.endingTime);
        this.comment = other.comment;
    }
    // --- Getters & Setters ---
    public String getTitle() {
        return title;
    }
    public void setTitle(String title) {
        if (title == null || title.trim().isEmpty()) {
            throw new IllegalArgumentException("Title cannot be empty.");
        }
        this.title = title.trim();
    }
    public Time getStartingTime() {
        return new Time(startingTime);
    }
    public void setStartingTime(Time startingTime) {
        if (startingTime == null) {
            throw new IllegalArgumentException("Starting time cannot be null.");
        }
        if (endingTime != null && startingTime.compareTo(endingTime) >= 0) {
            throw new IllegalArgumentException("Starting time must be strictly before ending time.");
        }
        this.startingTime = new Time(startingTime);
    }
    public Time getEndingTime() {
        return new Time(endingTime);
    }
    public void setEndingTime(Time endingTime) {
        if (endingTime == null) {
            throw new IllegalArgumentException("Ending time cannot be null.");
        }
        if (startingTime != null && startingTime.compareTo(endingTime) >= 0) {
            throw new IllegalArgumentException("Starting time must be strictly before ending time.");
        }
        this.endingTime = new Time(endingTime);
    }
    public String getComment() {
        return comment;
    }
    public void setComment(String comment) {
        this.comment = (comment == null) ? "" : comment.trim();
    }

    //equals, string method
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Activity other = (Activity) obj;
        return Objects.equals(this.title, other.title) &&
               Objects.equals(this.startingTime, other.startingTime) &&
               Objects.equals(this.endingTime, other.endingTime) &&
               Objects.equals(this.comment, other.comment);
    }
    @Override
    public String toString() {
        return "Title: " + title +
               "\nStart: " + startingTime +
               "\nEnd: " + endingTime +
               "\nComment: " + comment;
    }
}

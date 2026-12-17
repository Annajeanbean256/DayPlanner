package dayplanner;
import java.util.Objects;
/**
 * 
 * Assignment 3
 * Due: december 4 2026
 * Student ID: 1394030, Arianna Wallace
 * 
 * Activity superclass
 */
public abstract class Activity {
    private String title;
    private Time startingTime;
    private Time endingTime;
    private String comment;
    /**
     * Default constructor
     */
    public Activity() {
        this("Untitled", new Time(2026, 1, 1, 0, 0), new Time(2026, 1, 1, 0, 1), "");
    }
    /**
     * Full constructor
     */
    public Activity(String title, Time startingTime, Time endingTime, String comment) {
        if (title == null || title.trim().isEmpty()) {
            throw new PlannerIllegalArgumentException("Title cannot be empty.");
        }
        if (startingTime == null || endingTime == null) {
            throw new PlannerIllegalArgumentException("Starting time and ending time cannot be null.");
        }
        if (startingTime.compareTo(endingTime) >= 0) {
            throw new PlannerIllegalArgumentException("Starting time must be strictly before ending time.");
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
            throw new PlannerIllegalArgumentException("Cannot copy a null Activity.");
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
            throw new PlannerIllegalArgumentException("Title cannot be empty.");
        }
        this.title = title.trim();
    }
    public Time getStartingTime() {
        return new Time(startingTime);
    }
    public void setStartingTime(Time startingTime) {
        if (startingTime == null) {
            throw new PlannerIllegalArgumentException("Starting time cannot be null.");
        }
        if (endingTime != null && startingTime.compareTo(endingTime) >= 0) {
            throw new PlannerIllegalArgumentException("Starting time must be strictly before ending time.");
        }
        this.startingTime = new Time(startingTime);
    }
    public Time getEndingTime() {
        return new Time(endingTime);
    }
    public void setEndingTime(Time endingTime) {
        if (endingTime == null) {
            throw new PlannerIllegalArgumentException("Ending time cannot be null.");
        }
        if (startingTime != null && startingTime.compareTo(endingTime) >= 0) {
            throw new PlannerIllegalArgumentException("Starting time must be strictly before ending time.");
        }
        this.endingTime = new Time(endingTime);
    }
    public String getComment() {
        return comment;
    }
    public void setComment(String comment) {
        this.comment = (comment == null) ? "" : comment.trim();
    }

    /**
     * Returns the activity type name used in saved files.
     */
    public abstract String getType();

    /**
     * Formats this activity as a record for file output.
     */
    public String toFileString() {
        String startTimeStr = startingTime.toString().replace(", ", ",");
        String endTimeStr = endingTime.toString().replace(", ", ",");
        StringBuilder sb = new StringBuilder();
        sb.append("type = \"").append(getType()).append("\"\n");
        sb.append("title = \"").append(title).append("\"\n");
        sb.append("start = \"").append(startTimeStr).append("\"\n");
        sb.append("end = \"").append(endTimeStr).append("\"");
        if (comment != null && !comment.trim().isEmpty()) {
            sb.append("\ncomment = \"").append(comment).append("\"");
        }
        return sb.toString();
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

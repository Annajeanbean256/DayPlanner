package dayplanner;

/**
 * Thrown when a null value is used where a planner operation requires an object.
 * This remains unchecked so it can be thrown from {@link Comparable#compareTo}.
 */
public class PlannerNullPointerException extends NullPointerException {
    public PlannerNullPointerException(String message) {
        super(message);
    }
}

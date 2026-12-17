package dayplanner;

/**
 * Thrown when a value of an incompatible type is compared by the planner.
 * This remains unchecked so it can be thrown from {@link Comparable#compareTo}.
 */
public class PlannerClassCastException extends ClassCastException {
    public PlannerClassCastException(String message) {
        super(message);
    }
}

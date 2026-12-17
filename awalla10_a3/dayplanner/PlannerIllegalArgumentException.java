package dayplanner;

/**
 * Thrown when an argument violates a planner class invariant.
 */
public class PlannerIllegalArgumentException extends IllegalArgumentException {
    public PlannerIllegalArgumentException(String message) {
        super(message);
    }
}

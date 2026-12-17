/**
 * Assignment 3
 * Due: december 4 2026
 * Student ID: 1394030, Arianna Wallace
 */
package dayplanner;

public class Time implements Comparable {
    private int year;
    private int month;
    private int day;
    private int hour;
    private int min;

    
    //sets default format
    public Time(){
        this(2026,1,1,0,0);
    }

    /**
     * Constructor - time class
     * sets and initializes the variables for time
     */
    public Time(int year, int month, int day, int hour, int minute) {
        if (!isValid(year, month, day, hour, minute)) {
            throw new PlannerIllegalArgumentException("Invalid date/time values entered.");
        }
        this.year = year;
        this.month = month;
        this.day = day;
        this.hour = hour;
        this.min = minute;
    }
    public Time(Time other) {
        if (other != null) {
            this.year = other.year;
            this.month = other.month;
            this.day = other.day;
            this.hour = other.hour;
            this.min = other.min;
        } else {
            throw new PlannerIllegalArgumentException("Cannot copy a null Time object.");
        }
    }

     /**
     * Gets the year.
     * @return the year
     */
    public int getYear() {
        return year;
    }
    /**
     * Gets the month.
     * @return the month (1-12)
     */
    public int getMonth() {
        return month;
    }
    /**
     * Gets the day of the month.
     * @return the day
     */
    public int getDay() {
        return day;
    }
    /**
     * Gets the hour.
     * @return the hour (0-23)
     */
    public int getHour() {
        return hour;
    }
    /**
     * Gets the minute.
     * @return the minute (0-59)
     */
    public int getMin() {
        return min;
    }
    /**
     * Sets the year.
     * @param year the year to set (positive integer)
     */
    public void setYear(int year) {
        if (!isValid(year, this.month, this.day, this.hour, this.min)) {
            throw new PlannerIllegalArgumentException("Invalid year value.");
        }
        this.year = year;
    }
    /**
     * Sets the month.
     * @param month the month to set (1-12)
     */
    public void setMonth(int month) {
        if (!isValid(this.year, month, this.day, this.hour, this.min)) {
            throw new PlannerIllegalArgumentException("Invalid month value.");
        }
        this.month = month;
    }
    /**
     * Sets the day.
     * @param day the day to set (1-31 depending on month/year)
     */
    public void setDay(int day) {
        if (!isValid(this.year, this.month, day, this.hour, this.min)) {
            throw new PlannerIllegalArgumentException("Invalid day value.");
        }
        this.day = day;
    }
    /**
     * Sets the hour.
     * @param hour the hour to set (0-23)
     */
    public void setHour(int hour) {
        if (!isValid(this.year, this.month, this.day, hour, this.min)) {
            throw new PlannerIllegalArgumentException("Invalid hour value (must be 0-23).");
        }
        this.hour = hour;
    }
    /**
     * Sets the minute.
     * @param min the minute to set (0-59)
     */
    public void setMin(int min) {
        if (!isValid(this.year, this.month, this.day, this.hour, min)) {
            throw new PlannerIllegalArgumentException("Invalid minute value (must be 0-59).");
        }
        this.min = min;
    }

    //checks if the year is a leap year
    public static boolean isLeapYear(int year) {
        return (year % 4 == 0 && year % 100 != 0) || (year % 400 == 0);
    }

    //checks how many days are in the month
    public static int daysInMonth(int year, int month) {
        switch (month) {
            case 1: case 3: case 5: case 7: case 8: case 10: case 12:
                return 31;
            case 4: case 6: case 9: case 11:
                return 30;
            case 2:
                return isLeapYear(year) ? 29 : 28;
            default:
                return -1; // Invalid month
        }
    }

    //checks if the given date is vaild
    public static boolean isValid(int year, int month, int day, int hour, int minute) {
        // 1. Year must be a positive integer starting from 1
        if (year < 1) {
            return false;
        }
        // 2. Month must be between 1 and 12
        if (month < 1 || month > 12) {
            return false;
        }
        // 3. Day must be between 1 and the max days for that specific month & year
        int maxDays = daysInMonth(year, month);
        if (day < 1 || day > maxDays) {
            return false;
        }
        // 4. Hour must be between 0 and 23
        if (hour < 0 || hour > 23) {
            return false;
        }
        // 5. Minute must be between 0 and 59
        if (minute < 0 || minute > 59) {
            return false;
        }
        return true;
    }

    //compares values to one another 
    @Override
    public int compareTo(Object obj) {
        if (obj == null) {
            throw new PlannerNullPointerException("Cannot compare Time to null.");
        }
        if (getClass() != obj.getClass()) {
            throw new PlannerClassCastException("Cannot compare Time with " + obj.getClass().getName() + ".");
        }
        Time other = (Time) obj;
        if (this.year != other.year) {
            return this.year - other.year;
        }
        if (this.month != other.month) {
            return this.month - other.month;
        }
        if (this.day != other.day) {
            return this.day - other.day;
        }
        if (this.hour != other.hour) {
            return this.hour - other.hour;
        }
        return this.min - other.min;
    }

    //converts the values into a string
    @Override
    public String toString() {
        return String.format("%d/%d/%d, %d:%02d", year, month, day, hour, min);
    }

    //checks if the years are equal
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Time other = (Time) obj;
        return this.year == other.year &&
            this.month == other.month &&
            this.day == other.day &&
            this.hour == other.hour &&
            this.min == other.min;
    }


}

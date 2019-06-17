package main;

import java.io.Serializable;
import java.time.LocalDate;
import java.time.Period;

/**
 * Class used to set the dates for the rent of the billboards
 *
 * @author Yanis Buis
 */
public class Date implements Serializable {
    private LocalDate date;

    /**
     * Constructor for a new Date instantiated to the moment it was created
     */
    public Date() {
        date = LocalDate.now();
    }

    /**
     * Method to get a date at the defined time from now
     *
     * @param days the days to add to the time of creation of this date
     * @return a <code>Date</code> initialized x time after its creation time
     */
    public static Date at(int days) {
        Date date = new Date();
        date.addDays(days);

        return date;
    }


    /**
     * Add days to the Date.
     *
     * @param days the number of days do add
     * @return the date with added days
     */
    public Date addDays(int days) {
        Date d = this.clone();
        d.date = date.plusDays(days);
        return d;
    }

    /**
     * Period between this Date and the given Date
     *
     * @param date the Date we want to get the Period from
     * @return a Period of time between this Date and the given Date
     */
    public Period remains(Date date) {
        return Period.between(this.date, date.date);
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }

    /**
     * Period between to given Dates
     *
     * @param d1 the first Date
     * @param d2 the second Date
     * @return the Period of time between the two Dates
     */
    public static Period substract(Date d1, Date d2) {
        return Period.between(d1.date, d2.date);
    }

    /**
     * Clone this Date with the same attributes
     *
     * @return the cloned Date
     */
    public Date clone() {
        Date d = new Date();
        d.date = this.date;

        return d;
    }

    /**
     * Get this Date as a String
     *
     * @return this date in the format DD/MM/YYYY HH
     */
    @Override
    public String toString() {
        return date.toString();
    }
}

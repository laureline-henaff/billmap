package main;

import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.Period;

/**
 * Class used to set the dates for the rent of the billboards
 *
 * @author Yanis Buis
 */
public class Date {
    public static final DateFormat dateformat = new SimpleDateFormat("dd/MM/yyyy HH");
    private LocalDate date;

    public Date() {
        date = LocalDate.now();
    }

    /**
     * Method to get a date at the defined time from now
     *
     * @param days   the days to add to the time of creation of this date
     * @param weeks  the weeks to add to the time of creation of this date
     * @param months the months to add to the time of creation of this date
     * @param years  the years to add to the time of creation of this date
     * @return a <code>Date</code> initialized x time after its creation time
     */
    public static Date at(int days, int weeks, int months, int years) {
        Date date = new Date();
        date.addDays(days);
        date.addWeeks(weeks);
        date.addMonths(months);
        date.addYears(years);

        return date;
    }

<<<<<<< HEAD
    public Date addDays(int days) {
    	Date date = new Date();
    	date.setDate(date.date.plusDays(days));
        return date;
=======
    public void addDays(int days) {
        date = date.plusDays(days);

>>>>>>> 60e2a5ea2d8db219cf101e18ad6dc6c51207ce7c
    }

    public void addWeeks(int weeks) {
        date = date.plusWeeks(weeks);
    }

    public void addMonths(int months) {
        date = date.plusMonths(months);
    }

    public void addYears(int years) {
        date = date.plusYears(years);
    }

    public Period remains(Date date) {
        return Period.between(this.date, date.date);
    }
    
    public void setDate(LocalDate date) {
    	this.date = date;
    }

    @Override
    public String toString() {
        return dateformat.format(date);
    }
}

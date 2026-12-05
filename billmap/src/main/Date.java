package main;

import java.io.Serializable;
import java.time.LocalDate;
import java.time.Period;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;

/**
 * A day, used for the beginning and the end of the rentals.
 */
public class Date implements Serializable {
    private static final long serialVersionUID = 1L;
    public static final DateTimeFormatter FORMAT = DateTimeFormatter.ofPattern("dd/MM/yyyy");
    private LocalDate date;

    public Date() {
        date = LocalDate.now();
    }

    public Date(LocalDate date) {
        this.date = date;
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

    public void addDays(int days) {
        date = date.plusDays(days);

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

    /**
     * @return the number of days from today to this date (negative if this date is past)
     */
    public long daysFromToday() {
        return ChronoUnit.DAYS.between(LocalDate.now(), date);
    }

    public LocalDate getLocalDate() {
        return date;
    }

    @Override
    public String toString() {
        return FORMAT.format(date);
    }
}

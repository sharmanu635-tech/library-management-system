package com.library.lms.util;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class DateUtil {

    private DateUtil() {
    }

    public static LocalDate calculateDueDate(LocalDate borrowDate) {
        return borrowDate.plusDays(Constants.BORROW_PERIOD_DAYS);
    }

    public static double calculateFine(LocalDate dueDate, LocalDate returnDate) {
        if (dueDate == null || returnDate == null) {
            return 0.0;
        }
        if (returnDate.equals(dueDate) || returnDate.isBefore(dueDate)) {
            return 0.0;
        }
        long daysLate = ChronoUnit.DAYS.between(dueDate, returnDate);
        return daysLate * Constants.FINE_PER_DAY;
    }
}
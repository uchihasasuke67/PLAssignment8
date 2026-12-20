import java.time.DateTimeException;
import java.time.LocalDate;
import java.time.format.TextStyle;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Locale;

class Date implements Comparable<Date> {
    private int day;
    private int month;
    private int year;

    public Date() {
        this(1, 1, 2000);
    }

    public Date(int day, int month, int year) {
        this.day = day;
        this.month = month;
        this.year = year;
    }

    public Date(Date other) {
        this(other.day, other.month, other.year);
    }

    public int getDay() {
        return day;
    }

    public int getMonth() {
        return month;
    }

    public int getYear() {
        return year;
    }

    public boolean isValidDate() {
        if (year < 1 || month < 1 || month > 12 || day < 1) {
            return false;
        }
        int maxDays = daysInMonth(month, year);
        return day <= maxDays;
    }

    public boolean updateDate(int d, int m, int y) {
        Date candidate = new Date(d, m, y);
        if (!candidate.isValidDate()) {
            return false;
        }
        this.day = d;
        this.month = m;
        this.year = y;
        return true;
    }

    public String getDayOfWeek() {
        LocalDate localDate = toLocalDate();
        return localDate.getDayOfWeek().getDisplayName(TextStyle.FULL, Locale.ENGLISH);
    }

    public long calculateDifference(Date otherDate) {
        LocalDate first = this.toLocalDate();
        LocalDate second = otherDate.toLocalDate();
        return Math.abs(java.time.temporal.ChronoUnit.DAYS.between(first, second));
    }

    public void printDate() {
        if (!isValidDate()) {
            System.out.println("Invalid Date (" + day + "/" + month + "/" + year + ")");
            return;
        }
        LocalDate localDate = toLocalDate();
        String monthName = localDate.getMonth().getDisplayName(TextStyle.FULL, Locale.ENGLISH);
        System.out.println(monthName + " " + day + ", " + year);
    }

    @Override
    public int compareTo(Date other) {
        if (this.year != other.year) {
            return Integer.compare(this.year, other.year);
        }
        if (this.month != other.month) {
            return Integer.compare(this.month, other.month);
        }
        return Integer.compare(this.day, other.day);
    }

    private LocalDate toLocalDate() {
        if (!isValidDate()) {
            throw new IllegalStateException("Cannot convert invalid date: " + day + "/" + month + "/" + year);
        }
        try {
            return LocalDate.of(year, month, day);
        } catch (DateTimeException e) {
            throw new IllegalStateException("Invalid date state", e);
        }
    }

    private static boolean isLeapYear(int year) {
        return (year % 4 == 0 && year % 100 != 0) || (year % 400 == 0);
    }

    private static int daysInMonth(int month, int year) {
        return switch (month) {
            case 1, 3, 5, 7, 8, 10, 12 -> 31;
            case 4, 6, 9, 11 -> 30;
            case 2 -> isLeapYear(year) ? 29 : 28;
            default -> 0;
        };
    }

    @Override
    public String toString() {
        return String.format("%04d-%02d-%02d", year, month, day);
    }
}

public class Task11 {
    public static void main(String[] args) {
        Date validDate = new Date(29, 2, 2024);   // Leap year Feb 29
        Date invalidDate = new Date(29, 2, 2023); // Non-leap year Feb 29
        Date badMonth = new Date(10, 13, 2025);

        System.out.println("validDate valid? " + validDate.isValidDate());
        System.out.println("invalidDate valid? " + invalidDate.isValidDate());
        System.out.println("badMonth valid? " + badMonth.isValidDate());

        System.out.print("Formatted validDate: ");
        validDate.printDate();

        System.out.print("Formatted invalidDate: ");
        invalidDate.printDate();

        // Updating a Date object
        if (!validDate.updateDate(31, 4, 2024)) {
            System.out.println("Error: Failed to update validDate to April 31, 2024 (invalid day for April).");
        }
        if (validDate.updateDate(1, 1, 2023)) {
            System.out.print("Updated date: ");
            validDate.printDate();
        }

        // Day of the week
        Date target = new Date(20, 12, 2026);
        System.out.println("Day of week for " + target + ": " + target.getDayOfWeek());

        // Difference between two dates (across leap day)
        Date d1 = new Date(1, 1, 2024);
        Date d2 = new Date(1, 3, 2024);
        System.out.println("Difference between " + d1 + " and " + d2 + ": " + d1.calculateDifference(d2) + " days");

        // Sorting with Comparable<Date> and Collections.sort()
        List<Date> dates = new ArrayList<>();
        dates.add(new Date(15, 5, 2025));
        dates.add(new Date(1, 1, 2023));
        dates.add(new Date(10, 5, 2025));
        dates.add(new Date(31, 12, 2022));
        dates.add(new Date(10, 3, 2025));

        Collections.sort(dates);

        System.out.println("Sorted dates:");
        for (Date d : dates) {
            d.printDate();
        }

        // Handling invalid inputs with try/catch
        try {
            Date unparseable = new Date(30, 2, 2024);
            System.out.println(unparseable.getDayOfWeek());
        } catch (IllegalStateException e) {
            System.out.println("Error handling invalid date operation: " + e.getMessage());
        }
    }
}

import java.util.*;

public class Task11 {
    static class Date implements Comparable<Date> {
        private int day, month, year;
        private static final String[] MONTHS = {"January", "February", "March", "April", "May", "June",
                "July", "August", "September", "October", "November", "December"};
        private static final String[] DAYS = {"Monday", "Tuesday", "Wednesday", "Thursday",
                "Friday", "Saturday", "Sunday"};

        public Date() { this(1, 1, 1970); }
        public Date(int day, int month, int year) { this.day = day; this.month = month; this.year = year; }

        private static boolean isLeap(int y) { return (y % 4 == 0 && y % 100 != 0) || y % 400 == 0; }

        private static int daysInMonth(int m, int y) {
            switch (m) {
                case 2: return isLeap(y) ? 29 : 28;
                case 4: case 6: case 9: case 11: return 30;
                default: return 31;
            }
        }

        private static boolean valid(int d, int m, int y) {
            return y >= 1 && m >= 1 && m <= 12 && d >= 1 && d <= daysInMonth(m, y);
        }

        public boolean isValidDate() { return valid(day, month, year); }

        public boolean updateDate(int d, int m, int y) {
            if (!valid(d, m, y)) {
                System.out.println("Error: invalid date " + d + "/" + m + "/" + y + ", update rejected.");
                return false;
            }
            day = d; month = m; year = y;
            return true;
        }


        private long toDays() {
            long y = year - 1;
            long days = 365 * y + y / 4 - y / 100 + y / 400;
            for (int m = 1; m < month; m++) days += daysInMonth(m, year);
            return days + day;
        }

        public String getDayOfWeek() {

            return DAYS[(int) ((toDays() - 1) % 7)];
        }

        public long calculateDifference(Date other) { return Math.abs(toDays() - other.toDays()); }

        public void printDate() { System.out.println(MONTHS[month - 1] + " " + day + ", " + year); }

        @Override public int compareTo(Date o) {
            if (year != o.year) return Integer.compare(year, o.year);
            if (month != o.month) return Integer.compare(month, o.month);
            return Integer.compare(day, o.day);
        }
    }

    public static void main(String[] args) {
        Date d1 = new Date(15, 8, 2023);
        Date d2 = new Date(29, 2, 2023);
        Date d3 = new Date(29, 2, 2024);

        System.out.println("d1 valid: " + d1.isValidDate());
        System.out.println("d2 valid: " + d2.isValidDate());
        System.out.println("d3 valid: " + d3.isValidDate());
        if (!d2.isValidDate()) System.out.println("Error: d2 is not a valid date.");

        d1.updateDate(1, 1, 2023);
        d1.updateDate(31, 4, 2023);
        d1.printDate();
        System.out.println("Day of week: " + d1.getDayOfWeek());
        System.out.println("Difference d1-d3: " + d1.calculateDifference(d3) + " days");

        ArrayList<Date> list = new ArrayList<>();
        list.add(new Date(5, 3, 2024));
        list.add(new Date(10, 1, 2023));
        list.add(new Date(1, 3, 2024));
        list.add(new Date(25, 12, 2022));
        Collections.sort(list);
        System.out.println("Sorted:");
        for (Date d : list) d.printDate();
    }
}

import java.util.*;

class MyCalendarTwo {

    private List<int[]> bookings;
    private List<int[]> overlaps;

    public MyCalendarTwo() {
        bookings = new ArrayList<>();
        overlaps = new ArrayList<>();
    }

    public boolean book(int start, int end) {

        // Triple booking check
        for (int[] interval : overlaps) {
            if (Math.max(start, interval[0]) < Math.min(end, interval[1])) {
                return false;
            }
        }

        // Create new double-booked intervals
        for (int[] interval : bookings) {
            int s = Math.max(start, interval[0]);
            int e = Math.min(end, interval[1]);

            if (s < e) {
                overlaps.add(new int[]{s, e});
            }
        }

        bookings.add(new int[]{start, end});
        return true;
    }
}
/**
 * Your MyCalendarTwo object will be instantiated and called as such:
 * MyCalendarTwo obj = new MyCalendarTwo();
 * boolean param_1 = obj.book(startTime,endTime);
 */
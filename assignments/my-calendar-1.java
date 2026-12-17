/**
 * Problem: My Calendar I (https://leetcode.com/problems/my-calendar-i/)
 * Approach: Keep a list of booked [start, end) intervals and check a new booking against each one.
 *           Two half-open intervals overlap exactly when each starts before the other ends.
 * Time: O(n) per booking, O(n^2) overall  Space: O(n)
 */
class MyCalendar {
    List<int[]> booking;
    public MyCalendar() {
        booking = new ArrayList<int[]>();
    }
    
    public boolean book(int start, int end) {
        for(int[] schedule: booking){
            if(schedule[0] < end && start < schedule[1]){
                return false;
            }
        }
        booking.add(new int[]{start, end});
        return true;
    }
}

/**
 * Your MyCalendar object will be instantiated and called as such:
 * MyCalendar obj = new MyCalendar();
 * boolean param_1 = obj.book(start,end);
 */
//https://leetcode.com/problems/my-calendar-i/
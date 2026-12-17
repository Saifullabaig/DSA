/**
 * Problem: Minimum Number of Moves to Seat Everyone
 *          (https://leetcode.com/problems/minimum-number-of-moves-to-seat-everyone/)
 * Approach: Greedy: sort both seats and students and match them in order; pairing the i-th smallest
 *           student with the i-th smallest seat minimises the total distance.
 * Time: O(n log n)  Space: O(1) extra (sorting aside)
 */
class Solution {
    public int minMovesToSeat(int[] seats, int[] students) {
        int moves = 0;
        Arrays.sort(seats);
        Arrays.sort(students);
        for(int i=0;i<seats.length;i++){
            moves+=Math.abs(seats[i] - students[i]);
        }
        return moves;
    }
}
//https://leetcode.com/problems/minimum-number-of-moves-to-seat-everyone/
/**
 * Problem: Number of Students Unable to Eat Lunch
 *          (https://leetcode.com/problems/number-of-students-unable-to-eat-lunch/)
 * Approach: The queue order of students does not matter, since they keep rotating; only counts of
 *           each preference do. Serve sandwiches in stack order while someone wants the top one;
 *           when nobody does, the rest are stuck, so return the remaining students.
 * Time: O(n)  Space: O(1)
 */
class Solution {
    public int countStudents(int[] students, int[] sandwiches) {
        int circleCount = 0, squareCount = 0;
        for(int student: students){
            if(student == 1){
                squareCount++;
            }else{
                circleCount++;
            }
        }
        for(int sandwich: sandwiches){
            if(sandwich ==1){
                if(squareCount > 0){
                    squareCount--;
                }else{
                    break;
                }
            }
            if(sandwich == 0){
                if(circleCount > 0){
                    circleCount--;
                }else{
                    break;
                }
            }
        }
        return squareCount + circleCount;
    }
}
//https://leetcode.com/problems/number-of-students-unable-to-eat-lunch/
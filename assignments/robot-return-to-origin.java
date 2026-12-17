/**
 * Problem: Robot Return to Origin (https://leetcode.com/problems/robot-return-to-origin/)
 * Approach: Track the net horizontal (R/L) and vertical (U/D) displacement; the robot is back at
 *           the origin when both are 0.
 * Time: O(n)  Space: O(n) for the char array
 */
class Solution {
    public boolean judgeCircle(String moves) {
        char[] positions = moves.toCharArray();
        int uCount = 0;
        int rCount = 0;
        for(char pos : positions){
            if(pos == 'R'){
                rCount++;
            }
            else if(pos == 'L'){
                rCount--;
            }
            else if(pos == 'U'){
                uCount++;
            }else{
                uCount--;
            }
        }
        if(rCount == 0 && uCount == 0){
            return true;
        }
        return false;
    }
}
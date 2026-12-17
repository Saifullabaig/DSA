/**
 * Problem: Self Dividing Numbers (https://leetcode.com/problems/self-dividing-numbers/)
 * Approach: For each number in the range, check its digits one by one; it fails on a 0 digit or a
 *           digit that does not divide it.
 * Time: O((right - left) * digits)  Space: O(1) besides the output
 */
class Solution {
    public List<Integer> selfDividingNumbers(int left, int right) {
        List<Integer> result = new ArrayList<Integer>();
        for(int i=left;i<=right;i++){
            int temp = i;
            int flag = 1;
            while(temp>0){
                int rem = temp % 10;
                if(rem == 0 || i%rem !=0){
                    flag = 0;
                    break;
                }
                temp = temp/10;
            }
            if(flag == 1){
                result.add(i);
            }             
        }
        return result;
    }
}
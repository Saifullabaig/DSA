/**
 * Problem: Build an Array With Stack Operations
 *          (https://leetcode.com/problems/build-an-array-with-stack-operations/)
 * Approach: Walk the stream 1, 2, 3, ... with a counter. Every number below the next target value
 *           is pushed and immediately popped; the target value itself is pushed and kept. Stop
 *           after the last target, so numbers after it are never read.
 * Time: O(max(target))  Space: O(max(target)) for the output list
 */
class Solution {
    public List<String> buildArray(int[] target, int n) {
        List<String> ls = new ArrayList<>();
        int count = 1;
        for(int i=0;i<target.length; i++){
            while(count<target[i]){
                ls.add("Push");
                ls.add("Pop");
                count++;
            }
            ls.add("Push");
            count++;
        }
        return ls;
    }
}
//https://leetcode.com/problems/build-an-array-with-stack-operations/
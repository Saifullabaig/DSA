/**
 * Problem: Next Greater Element I (https://leetcode.com/problems/next-greater-element-i/)
 * Approach: Monotonic stack over nums2 from right to left: pop values <= num, so the top is num's
 *           next greater element (or -1). Store each answer in a map, then look up every element of
 *           nums1 (overwritten in place).
 * Time: O(n1 + n2)  Space: O(n2)
 */
class Solution {
    public int[] nextGreaterElement(int[] nums1, int[] nums2) {
        Stack<Integer> st = new Stack();
        HashMap<Integer,Integer> map = new HashMap();
        
        for(int i = nums2.length -1 ; i>=0 ; i--){
            int num = nums2[i];
            while(!st.isEmpty() && st.peek()<=num){
                st.pop();
            }
            if(st.isEmpty()){
                map.put(num, -1);
            }else{
                map.put(num, st.peek());
            }
            st.push(num);
        }
        for(int i=0;i<nums1.length;i++){
            nums1[i] = map.containsKey(nums1[i]) ? map.get(nums1[i]) : -1;
        }
        return nums1;
    }
}
//https://leetcode.com/problems/next-greater-element-i/
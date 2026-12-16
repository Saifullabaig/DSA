/**
 * Problem: Successful Pairs of Spells and Potions
 *          (https://leetcode.com/problems/successful-pairs-of-spells-and-potions/)
 * Approach: Sort potions, then for each spell binary-search the first potion whose product with the
 *           spell reaches success; every potion from that index on also works, giving m - index
 *           pairs. The product is computed in long to avoid overflow.
 * Time: O((n + m) log m)  Space: O(1) extra besides the output (sorting aside)
 */
class Solution {
    public int[] successfulPairs(int[] spells, int[] potions, long success) {
        int n = spells.length;
        int m = potions.length;
        int[] ans = new int[n];
        Arrays.sort(potions);
        for(int i=0;i<n;i++){
            int left = 0;
            int right = m-1;
            int count = 0;
            while(left<=right){
                int mid = left + (right-left)/2;
                if(spells[i]*1l*potions[mid] >= success){
                    right=mid-1;
                    count = Math.max(count,m - mid);
                }else{
                    left=mid+1;
                }
            }
            ans[i] = count;
        }
        return ans;
    }
}
//https://leetcode.com/problems/successful-pairs-of-spells-and-potions/
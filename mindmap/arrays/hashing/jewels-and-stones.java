/**
 * Problem: Jewels and Stones (https://leetcode.com/problems/jewels-and-stones/)
 * Approach: Store the jewel types in a HashSet and count how many stones are in it.
 * Time: O(|jewels| + |stones|)  Space: O(|jewels|)
 */
class Solution {
    public int numJewelsInStones(String jewels, String stones) {
        Set<Character> jewelSet = new HashSet<>();
        for(int i=0;i<jewels.length();i++){
            jewelSet.add(jewels.charAt(i));
        }
        int count = 0;
        for(int i=0;i<stones.length();i++){
            if(jewelSet.contains(stones.charAt(i))){
                count++;
            }
        }
        return count;
    }
}
//https://leetcode.com/problems/jewels-and-stones/
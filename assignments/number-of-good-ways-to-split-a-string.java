/**
 * Problem: Number of Good Ways to Split a String
 *          (https://leetcode.com/problems/number-of-good-ways-to-split-a-string/)
 * Approach: Start with counts of all characters as the right part. Move characters one at a time
 *           into the left part (a set of distinct characters), removing a character from the right
 *           map when its count reaches 0. A split is good when both sides have the same number of
 *           distinct characters.
 * Time: O(n)  Space: O(alphabet)
 */
class Solution {
    public int numSplits(String s) {
        HashMap<Character, Integer> map = new HashMap<>();
        for(int i=0;i<s.length();i++){
            char ch = s.charAt(i);
            map.put(ch, map.getOrDefault(ch,0)+1);
        }
        int ans = 0;
        HashSet<Character> set = new HashSet<>();
        for(int i=0;i<s.length();i++){
            char ch = s.charAt(i);
            if(map.containsKey(ch) && map.get(ch) > 0){
                map.put(ch, map.get(ch)-1);
                if(map.get(ch) == 0){
                    map.remove(ch);
                }
                set.add(ch);
                if(set.size() == map.size()){
                    ans++;
                }
            }
        }
        return ans;
    }
}
//https://leetcode.com/problems/number-of-good-ways-to-split-a-string/
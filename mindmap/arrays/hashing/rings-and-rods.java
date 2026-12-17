/**
 * Problem: Rings and Rods (https://leetcode.com/problems/rings-and-rods/)
 * Approach: Read the string two characters at a time (colour, rod) and add the rod number to that
 *           colour's set. Then count rods 0-9 that appear in all three colour sets.
 * Time: O(n)  Space: O(1) (at most 10 rods per set)
 */
class Solution {
    public int countPoints(String rings) {
        Set<Integer> r = new HashSet<>(), g = new HashSet<>(), b = new HashSet<>();
        for(int i=0;i<rings.length();i+=2){
            if(rings.charAt(i)=='R'){
                r.add(rings.charAt(i+1) - '0');
            }
            else if(rings.charAt(i)=='B'){
                b.add(rings.charAt(i+1) - '0');
            }
            else {
                g.add(rings.charAt(i+1) - '0');
            }
        }
        int ans = 0;
        for(int i=0;i<=9;i++){
            if(r.contains(i) && g.contains(i) && b.contains(i)){
                ans++;
            }
        }
        return ans;
    }
}
//https://leetcode.com/problems/rings-and-rods/
/**
 * Problem: Kids With the Greatest Number of Candies
 *          (https://leetcode.com/problems/kids-with-the-greatest-number-of-candies/)
 * Approach: Find the current maximum in one pass; a kid can have the most candies if candy +
 *           extraCandies >= that maximum.
 * Time: O(n)  Space: O(n) for the result
 */
class Solution {
    public List<Boolean> kidsWithCandies(int[] candies, int extraCandies) {
        int largest = -1;
        for(int candy: candies){
            if(candy > largest){
                largest = candy;
            }
        }
        List<Boolean> res = new ArrayList<>();
        for(int candy: candies){
            if(candy + extraCandies >= largest){
                res.add(true);
            }        
            else{
                res.add(false);
            }
        }
        return res;
    }
}
//https://leetcode.com/problems/kids-with-the-greatest-number-of-candies/
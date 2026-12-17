/**
 * Problem: Candy (https://leetcode.com/problems/candy/)
 * Approach: Two greedy passes. Left to right, a child rated higher than the left neighbour gets one
 *           more candy than that neighbour; right to left, a child rated higher than the right
 *           neighbour gets at least one more than it (max keeps the left-pass constraint). Sum the
 *           result.
 * Time: O(n)  Space: O(n)
 */
class Solution {
    public int candy(int[] ratings) {
        int n = ratings.length;
        int[] candies = new int[n];
        Arrays.fill(candies, 1);

        //left to right
        for(int i=1;i<n;i++){
            if(ratings[i] > ratings[i-1]){
                candies[i] = candies[i-1] + 1;
            }
        }
        //right to left
        for(int i=n-2;i>=0;i--){
            if(ratings[i] > ratings[i+1]){
                candies[i] = Math.max(candies[i] , candies[i+1]+1);
            }
        }
        int totalCandies = 0;
        for(int candy : candies){
            totalCandies+=candy;
        }
        return totalCandies;
    }
}
//https://leetcode.com/problems/candy/
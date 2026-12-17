/**
 * Problem: Lemonade Change (https://leetcode.com/problems/lemonade-change/)
 * Approach: Greedy count of $5 and $10 bills. A $10 needs one $5 back. For a $20, prefer giving $10
 *           + $5 (keeping $5 bills, which are more flexible) and fall back to three $5 bills.
 * Time: O(n)  Space: O(1)
 */
class Solution {
    public boolean lemonadeChange(int[] bills) {
        int five = 0;
        int ten = 0;
        for(int bill: bills){
            if(bill == 5){
                five++;
            }else if(bill == 10){
                if(five >= 1){
                    five--;
                    ten++;
                }else{
                    return false;
                }
            }else{
                if(ten >= 1 && five >= 1){
                    ten--;
                    five--;
                }else if(five >= 3){
                    five-=3;
                }else{
                    return false;
                }
            }
        }
        return true;
    }
}
//https://leetcode.com/problems/lemonade-change/
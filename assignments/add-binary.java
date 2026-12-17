/**
 * Problem: Add Binary (https://leetcode.com/problems/add-binary/)
 * Approach: Grade-school addition from the least significant end of both strings with a carry. Each
 *           step appends sum % 2 and carries sum / 2; the builder is reversed at the end.
 * Time: O(max(m, n))  Space: O(max(m, n))
 */
class Solution {
    public String addBinary(String a, String b) {
        StringBuilder sb = new StringBuilder();
        int i = a.length()-1;
        int j = b.length()-1;
        int carry =0 ;
        while(i>=0 || j>=0){
            int sum = carry;
            if(i>=0){
                sum+=a.charAt(i)-'0';
            }
            if(j>=0){
                sum+=b.charAt(j)-'0';
            }
            sb.append(sum%2);
            carry = sum/2;
            i--;
            j--;
        }
        if(carry!=0){
            sb.append(carry);
        }
        return sb.reverse().toString();
    }
}
//https://leetcode.com/problems/add-binary/
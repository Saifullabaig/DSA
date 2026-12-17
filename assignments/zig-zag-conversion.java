/**
 * Problem: Zigzag Conversion (https://leetcode.com/problems/zigzag-conversion/)
 * Approach: One StringBuilder per row. Walk the string down the rows 0..numRows-1, then back up
 *           rows numRows-2..1, and repeat; finally concatenate the rows. Note: numRows == 1 is not
 *           special-cased and the up loop simply does nothing, so it still works.
 * Time: O(n)  Space: O(n)
 */
class Solution {
    public String convert(String s, int numRows) {
        
        //define string builder
        StringBuilder[] sbs = new StringBuilder[numRows];
        for(int i=0;i<numRows;i++){
            sbs[i] = new StringBuilder();
        }
        
        char[] arr = s.toCharArray();
        int n = arr.length;
        int index = 0;
        
        while(index < n){
            //go down
            for(int j = 0; j < numRows && index < n; j++){
                sbs[j].append(arr[index++]);
            }
            
            //go up
            for(int j = numRows - 2; j > 0 && index < n ; j--){
                sbs[j].append(arr[index++]);
            }
        }
        
        //combine
        StringBuilder res = sbs[0];
        for(int i = 1; i< numRows;i++){
            res.append(sbs[i].toString());
        }
        return res.toString();
    }
}
//https://leetcode.com/problems/zigzag-conversion/
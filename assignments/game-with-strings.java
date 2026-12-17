//{ Driver Code Starts
// Initial Template for Java

import java.io.*;
import java.util.*;

class GFG{
    public static void main(String args[])throws IOException
    {
        BufferedReader in = new BufferedReader(new InputStreamReader(System.in));
        int t = Integer.parseInt(in.readLine());
        while(t-- > 0){
            String s = in.readLine();
            int k = Integer.parseInt(in.readLine());
            
            Solution ob = new Solution();
            System.out.println(ob.minValue(s, k));
        }
    }
}
// } Driver Code Ends


// User function Template for Java

/**
 * Problem: Game with String (https://www.geeksforgeeks.org/problems/game-with-string4100/1)
 * Approach: The value is the sum of squared character counts, so each removal should lower the
 *           largest count. Put all counts in a max-heap and decrement the top k times, then sum the
 *           squares of what is left.
 * Time: O(n + k log 26)  Space: O(26)
 */
class Solution{
    static int minValue(String s, int k){
        // code here
        int ans = 0;
        PriorityQueue<Integer> pq = new PriorityQueue<>(Collections.reverseOrder());
        HashMap<Character, Integer> map = new HashMap<>();
        for(int i = 0; i < s.length(); i++){
            map.put(s.charAt(i), map.getOrDefault(s.charAt(i), 0) + 1);
        }
        
        for(char ch: map.keySet()){
            pq.add(map.get(ch));
        }
        
        while(pq.size() > 0 && k > 0){
            int val = pq.remove();
            val--;
            pq.add(val);
            
            k--;
        }
        
        if(pq.size() == 0){
            return 0;
        }
        
        while(pq.size() > 0){
            ans += Math.pow(pq.remove(), 2);
        }
        
        return ans;
    }
}
//https://www.geeksforgeeks.org/problems/game-with-string4100/1?page=1&difficulty%5B%5D=0&status%5B%5D=solved&category%5B%5D=Heap&sortBy=submissions
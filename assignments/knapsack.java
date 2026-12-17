//{ Driver Code Starts
import java.util.*;
import java.io.*;
import java.lang.*;

class gfg
{
    public static void main(String args[])throws IOException
    {
        //reading input using BufferedReader class
        BufferedReader read = new BufferedReader(new InputStreamReader(System.in));
        
        //reading total testcases
        int t = Integer.parseInt(read.readLine());
        
        while(t-- > 0)
        {
            //reading number of elements and weight
            int n = Integer.parseInt(read.readLine());
            int w = Integer.parseInt(read.readLine());
            
            int val[] = new int[n];
            int wt[] = new int[n];
            
            String st[] = read.readLine().trim().split("\\s+");
            
            //inserting the values
            for(int i = 0; i < n; i++)
              val[i] = Integer.parseInt(st[i]);
             
            String s[] = read.readLine().trim().split("\\s+"); 
            
            //inserting the weigths
            for(int i = 0; i < n; i++)
              wt[i] = Integer.parseInt(s[i]);
              
            //calling method knapSack() of class Knapsack
            System.out.println(new Solution().knapSack(w, wt, val, n));
        }
    }
}




// } Driver Code Ends


/**
 * Problem: 0 - 1 Knapsack Problem
 *          (https://www.geeksforgeeks.org/problems/0-1-knapsack-problem0945/1)
 * Approach: Tabulation where dp[ind][w] is the best value using items 0..ind with capacity w. Base
 *           row: item 0 fits for every w >= wt[0]. Transition: dp[ind][w] = max(skip =
 *           dp[ind-1][w], take = val[ind] + dp[ind-1][w - wt[ind]]). func is the original plain
 *           recursion with the same recurrence (exponential, unused).
 * Time: O(n * W)  Space: O(n * W)
 */
class Solution 
{ 
    //Function to return max value that can be put in knapsack of capacity W.
    static int knapSack(int W, int wt[], int val[], int n) 
    { 
         // your code here 
         int[][] dp = new int[n][W+1];
         for(int i=wt[0];i<=W;i++){
             dp[0][i]=val[0];
         }
         for(int ind=1;ind<n;ind++){
             for(int w = 0;w<=W;w++){
                int not_take= 0 + dp[ind-1][w];
                int take = Integer.MIN_VALUE;
                if(wt[ind]<=w){
                    // Previous row: each item can be taken at most once
                    take = val[ind] + dp[ind-1][w-wt[ind]];
                }
                dp[ind][w] = Math.max(take, not_take);
             }
         }
        return dp[n-1][W];
    }
    static int func(int ind, int W, int wt[], int val[]){
    
        if(ind == 0){
            if(wt[0] <= W) return val[0];
            else return 0;
        }
        int not_take= 0 + func(ind-1, W, wt, val);
        int take = Integer.MIN_VALUE;
        if(wt[ind]<=W){
            take = val[ind] + func(ind-1, W-wt[ind], wt, val);
        }
        return Math.max(take, not_take);
    }
}



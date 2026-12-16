//{ Driver Code Starts
//Initial template for JAVA

import java.util.*;
import java.lang.*;
import java.io.*;
class GFG
{
    public static void main(String[] args) throws IOException
    {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        int T = Integer.parseInt(br.readLine().trim());
        while(T-->0)
        {
            int n = Integer.parseInt(br.readLine().trim());
            int[][] matrix = new int[n][n];
            for(int i = 0; i < n; i++){
                String[] s = br.readLine().trim().split(" ");
                for(int j = 0; j < n; j++)
                    matrix[i][j]  =Integer.parseInt(s[j]);
            }
            Solution obj = new Solution();
            obj.shortest_distance(matrix);
            for(int i = 0; i < n; i++){
                for(int j  = 0; j < n; j++){
                    System.out.print(matrix[i][j] + " ");
                }
                System.out.println();
            }
        }
    }
}

// } Driver Code Ends


//User function template for JAVA

/**
 * Problem: Floyd Warshall
 *          (https://www.geeksforgeeks.org/problems/implementing-floyd-warshall2042/1)
 * Approach: Replace -1 (no edge) with a large INF and set the diagonal to 0, then for every
 *           intermediate vertex k relax matrix[i][j] through k. Unreachable pairs are turned back
 *           into -1 at the end. Works in place on the input matrix.
 * Time: O(V^3)  Space: O(1) extra
 */
class Solution
{
    public void shortest_distance(int[][] matrix)
    {
        // Code here 
        int v = matrix.length;
        for(int i=0;i<v;i++){
            for(int j=0;j<v;j++){
                if(matrix[i][j] == -1){
                    matrix[i][j] = (int) 1e9;
                }
                if(i == j) matrix[i][j] = 0;
            }
        }
	    for(int k=0;k<v;k++){
	        for(int i=0;i<v;i++){
	            for(int j = 0;j<v;j++){
	                matrix[i][j] = Math.min(matrix[i][j], matrix[i][k]+ matrix[k][j]);
	            }
	        }
	    }
	    
        for(int i=0;i<v;i++){
            for(int j=0;j<v;j++){
                if(matrix[i][j] == (int) 1e9){
                    matrix[i][j] = -1;
                }
            }
        }
    }
}
//https://www.geeksforgeeks.org/problems/implementing-floyd-warshall2042/1
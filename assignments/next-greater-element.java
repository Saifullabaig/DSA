//{ Driver Code Starts
/*package whatever //do not write package name here */

import java.util.*;
import java.lang.*;
import java.io.*;

class GFG {
    
	public static void main (String[] args) throws IOException {
		BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
		int t = Integer.parseInt(br.readLine().trim());
		while(t-->0){
		    int n = Integer.parseInt(br.readLine().trim());
		    String inputLine[] = br.readLine().trim().split(" ");
		    long[] arr = new long[n];
		    for(int i=0; i<n; i++)arr[i]=Long.parseLong(inputLine[i]);
		    long[] res = new Solution().nextLargerElement(arr, n);
		    for (int i = 0; i < n; i++) 
		        System.out.print(res[i] + " ");
		    System.out.println();
		}
	}
}




// } Driver Code Ends


/**
 * Problem: Next Larger Element
 *          (https://www.geeksforgeeks.org/problems/next-larger-element-1587115620/1)
 * Approach: Monotonic stack scanned from right to left: pop values <= arr[i]; the remaining top is
 *           the next greater element (or -1), then push arr[i].
 * Time: O(n)  Space: O(n)
 */
class Solution
{
    //Function to find the next greater element for each element of the array.
    public static long[] nextLargerElement(long[] arr, int n)
    { 
        // Your code here
        long[] nge = new long[n];
        Stack<Long> s = new Stack<>();
        for(int i=n-1;i>=0;i--){
            while(!s.isEmpty() && s.peek() <= arr[i]){
                s.pop();
            }
            if(!s.isEmpty()){
                nge[i] = s.peek();
            }else{
                nge[i] = -1;
            }
            s.push(arr[i]);
        }
        return nge;
    } 
}
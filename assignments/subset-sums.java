//{ Driver Code Starts
//Initial Template for Java
import java.io.*;
import java.util.*;

class GFG
{
    public static void main(String args[])throws IOException
    {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();
        while(t-- > 0)
        {
            int N=sc.nextInt();
			ArrayList<Integer> arr = new ArrayList<>();
			for(int i = 0; i < N ; i++){
			    arr.add(sc.nextInt());
			}
            Solution ob = new Solution();
         
            ArrayList<Integer> ans = ob.subsetSums(arr,N);
            Collections.sort(ans);
            for(int sum : ans){
                System.out.print(sum+" ");
            }
            System.out.println();
        }  
    }
}

// } Driver Code Ends


//User function Template for Java//User function Template for Java
/**
 * Problem: Subset Sums (https://www.geeksforgeeks.org/problems/subset-sums2234/1)
 * Approach: Pick / not-pick recursion over the elements, carrying the running sum; every leaf (ind
 *           == N) records one subset's sum. The sums are sorted at the end.
 * Time: O(2^N log 2^N) = O(2^N * N)  Space: O(2^N) for the output
 */
class Solution{
    ArrayList<Integer> subsetSums(ArrayList<Integer> arr, int N){
        // code here
        ArrayList<Integer> ans = new ArrayList<Integer>();
        find(0, 0, arr, N, ans);
        Collections.sort(ans);
        return ans;
    }
    void find(int ind, int sum, ArrayList<Integer> arr, int N, ArrayList<Integer> ans){
        if(ind == N){
            ans.add(sum);
            return;
        }
        find(ind+1, sum+arr.get(ind), arr, N, ans);
        find(ind+1, sum, arr, N, ans);
    }
}
//https://www.geeksforgeeks.org/problems/subset-sums2234/1
//{ Driver Code Starts
// Initial Template for Java
import java.util.*;
import java.lang.*;
import java.io.*;
class GFG {
    public static void main(String[] args) throws IOException {
        BufferedReader br =
            new BufferedReader(new InputStreamReader(System.in));
        int T = Integer.parseInt(br.readLine().trim());
        while (T-- > 0) {
            String[] s = br.readLine().trim().split(" ");
            int V = Integer.parseInt(s[0]);
            int E = Integer.parseInt(s[1]);
            ArrayList<ArrayList<Integer>> adj =
                new ArrayList<ArrayList<Integer>>();
            for (int i = 0; i < V; i++) adj.add(new ArrayList<Integer>());
            for (int i = 0; i < E; i++) {
                String[] S = br.readLine().trim().split(" ");
                int u = Integer.parseInt(S[0]);
                int v = Integer.parseInt(S[1]);
                adj.get(u).add(v);
                adj.get(v).add(u);
            }
            Solution obj = new Solution();
            ArrayList<Integer> ans = obj.dfsOfGraph(V, adj);
            for (int i = 0; i < ans.size(); i++)
                System.out.print(ans.get(i) + " ");
            System.out.println();
        }
    }
}

// } Driver Code Ends


/**
 * Problem: DFS of Graph
 *          (https://www.geeksforgeeks.org/problems/depth-first-traversal-for-a-graph/1)
 * Approach: Recursive depth-first search starting at vertex 0, visiting neighbours in
 *           adjacency-list order. A node is added to the answer the first time it is reached and
 *           skipped afterwards.
 * Time: O(V + E)  Space: O(V) for the visited array and recursion stack
 */
class Solution {
    // Function to return a list containing the DFS traversal of the graph.
    public ArrayList<Integer> dfsOfGraph(int V, ArrayList<ArrayList<Integer>> adj) {
        // Code here
        ArrayList<Integer> ans = new ArrayList<>();
        int[] vis = new int[V];
        dfs(0, adj, vis, ans);
        return ans;
    }
    void dfs(int i, ArrayList<ArrayList<Integer>> adj, int[] vis, ArrayList<Integer> ans){
        if(vis[i] == 1){
            return;
        }
        ans.add(i);
        vis[i] = 1;
        for(Integer it: adj.get(i)){
            dfs(it, adj, vis, ans);
        }
    }
}

//https://www.geeksforgeeks.org/problems/depth-first-traversal-for-a-graph/1
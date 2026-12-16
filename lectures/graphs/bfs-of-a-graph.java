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
            ArrayList<ArrayList<Integer>> adj = new ArrayList<>();
            for (int i = 0; i < V; i++) adj.add(i, new ArrayList<Integer>());
            for (int i = 0; i < E; i++) {
                String[] S = br.readLine().trim().split(" ");
                int u = Integer.parseInt(S[0]);
                int v = Integer.parseInt(S[1]);
                adj.get(u).add(v);
                // adj.get(v).add(u);
            }
            Solution obj = new Solution();
            ArrayList<Integer> ans = obj.bfsOfGraph(V, adj);
            for (int i = 0; i < ans.size(); i++)
                System.out.print(ans.get(i) + " ");
            System.out.println();
        }
    }
}

// } Driver Code Ends


/**
 * Problem: BFS of Graph (https://www.geeksforgeeks.org/problems/bfs-traversal-of-graph/1)
 * Approach: Standard breadth-first search from vertex 0 with a queue. A vertex is marked visited
 *           when it is enqueued, so each vertex is added to the answer exactly once in level order.
 * Time: O(V + E)  Space: O(V)
 */
class Solution {
    // Function to return Breadth First Traversal of given graph.
    public ArrayList<Integer> bfsOfGraph(int V, ArrayList<ArrayList<Integer>> adj) {
        // Code here
        ArrayList<Integer> ans = new ArrayList<Integer>();
        int[] vis = new int[V];
        Queue<Integer> q = new LinkedList<>();
        q.add(0);
        vis[0] = 1;
        while(!q.isEmpty()){
            int num = q.poll();
            ans.add(num);
            for(Integer it: adj.get(num)){
                if(vis[it] == 0){
                    vis[it] = 1;
                    q.add(it);
                }
                
            }
        }
        return ans;
    }
}

//https://www.geeksforgeeks.org/problems/bfs-traversal-of-graph/1
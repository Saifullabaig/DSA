/**
 * Problem: Is Graph Bipartite? (https://leetcode.com/problems/is-graph-bipartite/)
 * Approach: Two-colour the graph with DFS, starting a new DFS in each uncoloured component. Each
 *           neighbour gets the opposite colour (1 - col); finding a neighbour that already has the
 *           same colour as the current node means an odd cycle, so the graph is not bipartite.
 * Time: O(V + E)  Space: O(V)
 */
class Solution {
    public boolean isBipartite(int[][] graph) {
        int n = graph.length;
        int[] color = new int[n];
        List<List<Integer>> adj = new ArrayList<>();
        for(int i=0;i<n; i++){
            color[i] = -1;
        }
        for(int i=0;i<n;i++){
            if(color[i] == -1){
                if(dfs(i, 0, graph, color) == false) return false;
            }
        }
        return true;
    }
    private boolean dfs(int node,int col, int[][] adj, int[] color){
        color[node] = col;
        for(int it: adj[node]){
            if(color[it]==-1){
                if(dfs(it, 1-col, adj, color) == false) return false;
            }
            else if(color[it] == col) return false;
        }
        return true;
    }
}
//https://leetcode.com/problems/is-graph-bipartite/
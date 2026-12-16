import java.util.LinkedList;
import java.util.List;
import java.util.Queue;
/**
 * Problem: Detect Cycle in an Undirected Graph (Coding Ninjas:
 *          https://www.codingninjas.com/studio/problems/detect-cycle-in-an-undirected-graph-_758967)
 * Approach: DFS from every unvisited vertex, passing along the parent. A visited neighbour other
 *           than the parent closes a cycle; the parent check stops the edge we just came through
 *           from being counted as one.
 * Time: O(V + E)  Space: O(V) for the visited array and recursion stack
 */
public class Solution {
    static class Graph {
        boolean detectCycle(int V, List<List<Integer>> adj) {
            // Write your code here.
            int[] vis = new int[V+1];
            for(int i=0;i<V;i++){
                if(vis[i] == 0){
                    if(dfs(i,-1, adj,V,vis)){
                        return true;
                    }
                }
            }
            return false;
        }

        boolean dfs(int node, int parent, List<List<Integer>> adj, int V, int[] vis){
            vis[node] = 1;
            for(int adjNode: adj.get(node)){
                if(vis[adjNode] == 0){
                    if(dfs(adjNode, node, adj, V, vis)) return true;
                }else if(parent != adjNode){
                    return true;
                }
            }
            return false;
        }
    };
}
//https://www.codingninjas.com/studio/problems/detect-cycle-in-an-undirected-graph-_758967?utm_source=striver&utm_medium=website&utm_campaign=a_zcoursetuf&leftPanelTabValue=SUBMISSION
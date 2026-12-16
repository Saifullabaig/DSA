/**
 * Problem: Find Eventual Safe States (https://leetcode.com/problems/find-eventual-safe-states/)
 * Approach: Reverse every edge and run Kahn's topological sort. In the reversed graph a node's
 *           in-degree is its original out-degree, so terminal nodes start in the queue; any node
 *           whose outgoing edges all lead to safe nodes eventually reaches in-degree 0. Nodes on or
 *           leading into cycles never do. The result is sorted at the end.
 * Time: O(V + E + V log V)  Space: O(V + E)
 */
class Solution {
    public List<Integer> eventualSafeNodes(int[][] graph) {
        List<List<Integer>> revAdj = new ArrayList<>();
        int V = graph.length;
        int[] indegree = new int[V];
        for(int i=0;i<V;i++){
            revAdj.add(new ArrayList<>());
        }
        for(int i=0;i<V;i++){
            for(int it: graph[i]){
                // Reverse edge i -> it; indegree[i] counts i's original out-edges
                revAdj.get(it).add(i);
                indegree[i]++;
            }
        }
        Queue<Integer> q = new LinkedList<>();
        for(int i=0;i<V;i++){
            if(indegree[i] == 0) q.add(i);
        }
        List<Integer> safeNodes = new ArrayList<>();
        int count = 0;
        while(!q.isEmpty()){
            int node = q.poll();
            safeNodes.add(node);
            for(int it: revAdj.get(node)){
                indegree[it]--;
                if(indegree[it] == 0) q.add(it);
            }
        }
        Collections.sort(safeNodes);
        return safeNodes;
    }
}
//https://leetcode.com/problems/find-eventual-safe-states/
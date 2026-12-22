/**
 * Problem: Largest Distance between nodes of a Tree
 *          (https://www.interviewbit.com/problems/largest-distance-between-nodes-of-a-tree/)
 * Approach: The file holds two versions. Both find the tree's diameter with the double-sweep trick:
 *           build an undirected graph from the parent array, find the farthest node from any start,
 *           then the farthest distance from that node is the diameter. Solution uses recursive DFS
 *           with static state, reset on every call; SolutionBfs uses BFS with a visited set and
 *           returns [node, distance] of the last node dequeued. Rename it to Solution to submit it.
 * Time: O(n)  Space: O(n)
 */
public class Solution {
    static int N = 40005;
    static int ans = 0;
    static int node = 0;
    static boolean[] vis;
    static ArrayList<Integer>[] G;

    public int solve(ArrayList<Integer> A) {
        //size of the parent array
        int n = A.size();

        vis = new boolean[n];
        G = new ArrayList[n];

        // making the graph
        for(int i = 0; i < n; i++){
            G[i] = new ArrayList<Integer>();
        }

        // adding edges to graph
        for(int i=0; i<n; i++){
            int par = A.get(i);
            if(par != -1){
                G[i].add(par);
                G[par].add(i);
            }
        }

        //filling vis array to 0
        Arrays.fill(vis, false);

        //running first dfs to find the farthest node from root.
        //It will be stored in variable root.
        ans=0;
        node=0;
        dfs(0 , 0);

        //running second dfs to find the farthest node from TreeNode node (as found in last dfs).
        //This distance will be stored in variable ans.
        Arrays.fill(vis, false);
        ans = 0;
        dfs(node , 0);

        //ans is the required result
        return ans;
    }

    public static void dfs(int root , int d){
        //standard dfs subroutine
        vis[root] = true;

        if(d>ans){ 
            ans=d;
            node=root;
        }

        for(Integer node: G[root]){
            if(vis[node] == false){
                dfs(node , d+1);
            }
        }
    }
}


class SolutionBfs {
    public int solve(ArrayList<Integer> list) {
        List<List<Integer>> adj = new ArrayList<>(list.size());
        for(int i = 0; i < list.size(); i++){
            adj.add(new ArrayList<>());
        }
        
        int root = 0;
        for(int i = 0; i < list.size(); i++){
            if(list.get(i) == -1) root = i;
            else {
                adj.get(list.get(i)).add(i);
                adj.get(i).add(list.get(i));
            }
        }
        
        int[] far = bfs(adj, root);
        
        int[] ans = bfs(adj, far[0]);
        
        return ans[1];
        
        
    }
    
    
    private int[] bfs(List<List<Integer>> adj, int root){
        
        Set<Integer> visited = new HashSet<>();
        Queue<int[]> queue = new LinkedList<>();
        queue.offer(new int[]{root, 0});
        visited.add(root);
        int[] node = null;
        while(!queue.isEmpty()){
            node = queue.poll();
            for(int child : adj.get(node[0])){
                if(visited.contains(child)) continue;
                visited.add(child);
                queue.offer(new int[]{child, node[1] + 1});
            }
        }
        
        return node;
    }
}



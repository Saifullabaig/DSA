/**
 * Problem: Number of Ways to Arrive at Destination
 *          (https://leetcode.com/problems/number-of-ways-to-arrive-at-destination/)
 * Approach: Dijkstra from node 0 that also counts shortest paths. When an edge gives a strictly
 *           shorter distance, the neighbour inherits ways[node]; when it gives an equal distance,
 *           ways[node] is added to the neighbour's count (mod 1e9+7). Distances are kept as long
 *           because path sums can exceed int.
 * Time: O(E log V)  Space: O(V + E)
 */
class Solution {
    public class Pair{
        int node;
        long d;
        Pair(int node, long d){
            this.node = node;
            this.d = d;
        }
    }
    public int MOD = (int) (1e9 + 7);
    public int countPaths(int n, int[][] roads) {
        ArrayList<ArrayList<Pair>> adj = new ArrayList<>();
        for(int i=0;i<n;i++){
            adj.add(new ArrayList<>());
        }
        for(int i=0;i<roads.length;i++){
            adj.get(roads[i][0]).add(new Pair(roads[i][1], (long) roads[i][2]));
            adj.get(roads[i][1]).add(new Pair(roads[i][0], (long) roads[i][2]));
        }
        PriorityQueue<Pair> pq = new PriorityQueue<>((a,b) -> Long.compare(a.d, b.d));
        pq.add(new Pair(0,0));
        long[] dist = new long[n];
        Arrays.fill(dist, Long.MAX_VALUE/2);
        dist[0] = 0;
        int[] ways = new int[n];
        ways[0] = 1;
        while(!pq.isEmpty()){
            Pair p = pq.poll();
            int node = p.node;
            long d = p.d;
            for(Pair np: adj.get(node)){
                int newNode = np.node;
                long newD = np.d;
                if(d+newD < dist[newNode]){
                    // Found a strictly shorter path: previous counts for newNode are no longer shortest
                    ways[newNode] = ways[node];
                    dist[newNode] = d + newD;
                    pq.add(new Pair(newNode, d+newD));
                }else if(d+newD == dist[newNode]){
                    // Another shortest path of the same length: add its ways
                    ways[newNode] = (ways[newNode] + ways[node])%MOD;
                }
            }
        }
        return ways[n-1]%MOD;
    }
}
//https://leetcode.com/problems/number-of-ways-to-arrive-at-destination/
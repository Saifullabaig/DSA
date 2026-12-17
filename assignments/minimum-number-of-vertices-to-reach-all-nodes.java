/**
 * Problem: Minimum Number of Vertices to Reach All Nodes
 *          (https://leetcode.com/problems/minimum-number-of-vertices-to-reach-all-nodes/)
 * Approach: In a DAG, a node with in-degree 0 cannot be reached from anywhere else and so must be
 *           chosen, while every other node is reachable from some in-degree-0 node. Return all
 *           nodes with in-degree 0.
 * Time: O(n + E)  Space: O(n)
 */
class Solution {
    public List<Integer> findSmallestSetOfVertices(int n, List<List<Integer>> edges) {
        int[] count = new int[n+1];
        for(List<Integer> i: edges){
            count[i.get(1)]++;
        }
        List<Integer> res = new ArrayList<>();
        for(int i=0;i<n;i++){
            if(count[i] == 0){
                res.add(i);
            }
        }
        return res;
    }
}
//https://leetcode.com/problems/minimum-number-of-vertices-to-reach-all-nodes/
/*
There is an undirected star graph consisting of n nodes labeled from 1 to n. A star graph is a graph where there is one center node and exactly n - 1 edges that connect the center node with every other node.

You are given a 2D integer array edges where each edges[i] = [ui, vi] indicates that there is an edge between the nodes ui and vi. Return the center of the given star graph.

Example 1
image

Input
edges = [[1,2],[2,3],[4,2]]
Output
2
Explanation:
As shown in the figure above, node 2 is connected to every other node, so 2 is the center.

Example 2
Input
edges = [[1,2],[5,1],[1,3],[1,4]]
Output
1
Constraints:
3 <= n <= 10^5
edges.length == n - 1
edges[i].length == 2
1 <= u, v <= n
u != v
The given edges represent a valid star graph.
*/

import java.util.*;
/**
 * Problem: Find Center of Star Graph (mock-test version; same as
 *          https://leetcode.com/problems/find-center-of-star-graph/)
 * Approach: Count the degree of every node; the center is the node that appears in all n - 1 edges.
 *           (Comparing the endpoints of just the first two edges would also find it in O(1).)
 * Time: O(n)  Space: O(n)
 */
class Solution {
    public int findCenter(int[][] e) {
      Map<Integer, Integer> freq = new HashMap<>();
      for(int[] edge: e){
        freq.put(edge[0], freq.getOrDefault(edge[0], 0)+1);
        freq.put(edge[1], freq.getOrDefault(edge[1], 0)+1);
      }

      for(Map.Entry<Integer, Integer> entry: freq.entrySet()){
        if(entry.getValue() == e.length)
        {
          return entry.getKey();
        }      
      }
      return -1;
    }
}


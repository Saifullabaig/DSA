/**
 * Problem: Course Schedule (https://leetcode.com/problems/course-schedule/)
 * Approach: Cycle detection with Kahn's algorithm. Build a graph from each course to its
 *           prerequisite, compute in-degrees and run BFS topological sort. All courses can be
 *           finished exactly when the topological order contains every node, i.e. the graph has no
 *           cycle.
 * Time: O(V + E)  Space: O(V + E)
 */
class Solution {
    public boolean canFinish(int numCourses, int[][] prerequisites) {
        ArrayList<ArrayList<Integer>> adj = new ArrayList<>();
        for(int i=0;i<numCourses;i++){
            adj.add(new ArrayList<>());
        }
        int m = prerequisites.length;
        for(int i=0;i<m;i++){
            adj.get(prerequisites[i][0]).add(prerequisites[i][1]);
        }

        int[] indegree  = new int[numCourses];
        for(int i=0;i<numCourses;i++){
            for(int it: adj.get(i)){
                indegree[it]++;
            }
        }
        Queue<Integer> q = new LinkedList<>();
        for(int i=0;i<numCourses;i++){
            if(indegree[i]==0) q.add(i);
        }

        List<Integer> topo = new ArrayList<>();
        while(!q.isEmpty()){
            int node = q.poll();
            topo.add(node);
            for(int it: adj.get(node)){
                indegree[it]--;
                if(indegree[it] == 0) q.add(it);
            }
        }
        if(topo.size() == numCourses) return true;
        return false;
    }
}
//https://leetcode.com/problems/course-schedule/
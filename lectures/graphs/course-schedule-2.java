/**
 * Problem: Course Schedule II (https://leetcode.com/problems/course-schedule-ii/)
 * Approach: Kahn's algorithm (BFS topological sort). Edges go from prerequisite to course, courses
 *           with in-degree 0 are taken first, and removing a course lowers its dependants'
 *           in-degrees. If fewer than numCourses nodes were output there is a cycle, so an empty
 *           array is returned.
 * Time: O(V + E)  Space: O(V + E)
 */
class Solution {
    public int[] findOrder(int numCourses, int[][] prerequisites) {
        ArrayList<ArrayList<Integer>> adj = new ArrayList<>();
        for(int i=0;i<numCourses;i++){
            adj.add(new ArrayList<>());
        }
        int m = prerequisites.length;
        for(int i=0;i<m;i++){
            adj.get(prerequisites[i][1]).add(prerequisites[i][0]);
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
        int count=0;
        int[] topo = new int[numCourses];
        while(!q.isEmpty()){
            int node = q.poll();
            topo[count++] = node;
            for(int it: adj.get(node)){
                indegree[it]--;
                if(indegree[it] == 0) q.add(it);
            }
        }
        
        if(count == numCourses)return topo;
        return new int[]{};
    }
}
//https://leetcode.com/problems/course-schedule-ii/
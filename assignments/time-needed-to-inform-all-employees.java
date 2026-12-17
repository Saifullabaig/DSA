/**
 * Problem: Time Needed to Inform All Employees
 *          (https://leetcode.com/problems/time-needed-to-inform-all-employees/)
 * Approach: Build the manager -> subordinates tree and BFS from the head, carrying the time at
 *           which each employee hears the news (parent time + parent's informTime). The answer is
 *           the maximum time over all employees.
 * Time: O(n)  Space: O(n)
 */
class Solution {
    public int numOfMinutes(int n, int headID, int[] manager, int[] informTime) {
        List<Integer>[] adj = new ArrayList[n];
        for(int i=0;i<n;i++){
            adj[i] = new ArrayList<>();
        }
        for(int i=0;i<n;i++){
            if(i==headID) continue;
            adj[manager[i]].add(i);
        }
        Queue<int[]> q = new LinkedList<>();
        int maxT = 0;
        int vis = 0;
        q.add(new int[]{headID, 0});
        while(!q.isEmpty()){
            int[] front = q.poll();
            maxT = Math.max(maxT, front[1]);
            vis++;
            if(vis == n){
                return maxT;
            }
            for(int i: adj[front[0]]){
                q.offer(new int[]{i, front[1]+informTime[front[0]]});
            }
        }
        return maxT;
    }
}
//https://leetcode.com/problems/time-needed-to-inform-all-employees/
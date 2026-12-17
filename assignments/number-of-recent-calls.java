/**
 * Problem: Number of Recent Calls (https://leetcode.com/problems/number-of-recent-calls/)
 * Approach: Pings arrive in increasing time order, so keep them in a queue and drop pings older
 *           than t - 3000 from the front. The queue size is the number of calls in the window.
 * Time: O(1) amortised per ping  Space: O(calls within 3000 ms)
 */
class RecentCounter {
    private Queue<Integer> requests;
    public RecentCounter() {
       this.requests = new LinkedList<>();
    }
    
    public int ping(int t) {
        requests.add(t);
        while (requests.peek() < t - 3000) {
            requests.poll();
        }
        return requests.size();
    }
}

/**
 * Your RecentCounter object will be instantiated and called as such:
 * RecentCounter obj = new RecentCounter();
 * int param_1 = obj.ping(t);
 */
//https://leetcode.com/problems/number-of-recent-calls/
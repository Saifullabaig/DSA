/**
 * Problem: Task Scheduler (https://leetcode.com/problems/task-scheduler/)
 * Approach: Greedy idle-slot counting. The most frequent task (frequency f) creates f - 1 gaps of
 *           length n between its runs, i.e. (f - 1) * n idle slots. Every other task fills min(its
 *           frequency, f - 1) of those slots. If idle slots remain they are added to the task
 *           count; otherwise no idling is needed and the answer is just the number of tasks.
 * Time: O(N + 26 log 26)  Space: O(26)
 */
class Solution {
    public int leastInterval(char[] tasks, int n) {
        int[] frequencies = new int[26];
        for(char task: tasks){
            frequencies[task-'A']++;
        }
        Arrays.sort(frequencies);
        int maxFrequency = frequencies[25]-1;
        int idleSlots = maxFrequency * n;
        for(int i=24;i>=0 && frequencies[i]>0;i--){
            // A task with the same max frequency fills one slot per gap; its last copy goes after the final run
            idleSlots -= Math.min(frequencies[i], maxFrequency);
        }
        return idleSlots > 0 ? idleSlots + tasks.length : tasks.length;
    }
}
//https://leetcode.com/problems/task-scheduler/
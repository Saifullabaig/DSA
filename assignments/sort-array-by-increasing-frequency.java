/**
 * Problem: Sort Array by Increasing Frequency
 *          (https://leetcode.com/problems/sort-array-by-increasing-frequency/)
 * Approach: Count frequencies in a map, then sort the values by frequency ascending and, for equal
 *           frequency, by value descending.
 * Time: O(n log n)  Space: O(n)
 */
class Solution {
    public int[] frequencySort(int[] nums) {
        Map<Integer, Integer> map = new HashMap<>();
        List<Integer> ans = new ArrayList<>();
        for (int n : nums) {                            
            ans.add(n);
            map.put(n, map.getOrDefault(n, 0) + 1);
        }

        Collections.sort(ans, (a, b) ->                 
            // Integer == compares references; it works here only because counts stay small enough to be cached (<= 127 within the constraints)
            (map.get(a) == map.get(b))? b - a : map.get(a) - map.get(b)
        );

        return ans.stream().mapToInt(i -> i).toArray(); // O(n)
    }
}

// TC: O(n) + O(n * logn) + O(n) => O(n * logn)
// SC: O(n)
//https://leetcode.com/problems/sort-array-by-increasing-frequency/
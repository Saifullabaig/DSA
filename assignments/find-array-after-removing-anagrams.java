/**
 * Problem: Find Resultant Array After Removing Anagrams
 *          (https://leetcode.com/problems/find-resultant-array-after-removing-anagrams/)
 * Approach: Compare each word's sorted letters with those of the last kept word; keep the word only
 *           if they differ (i.e. it is not an anagram of its kept predecessor).
 * Time: O(n * k log k) for words of length up to k  Space: O(k) besides the output
 */
class Solution {
    public List<String> removeAnagrams(String[] words) {
        String prev = "";
        List<String> res = new ArrayList<>();
        for(int i=0;i<words.length;i++){
            char[] ch = words[i].toCharArray();
            Arrays.sort(ch);
            String curr = String.valueOf(ch);
            if(!curr.equals(prev)){
                res.add(words[i]);
                prev = curr; 
            }
        }
        return res;
    }
}
//https://leetcode.com/problems/find-resultant-array-after-removing-anagrams/
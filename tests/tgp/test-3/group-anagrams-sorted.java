/**
 * Problem: Group Anagrams, printed in sorted order (a variant of
 *          https://leetcode.com/problems/group-anagrams/)
 * Approach: Use each word's sorted characters as a hash map key, so anagrams fall into the same
 *           group. Each group is then sorted, groups are ordered by their first word, and they are
 *           printed one group per line.
 * Time: O(n * k log k + n log n) for n words of length up to k (sorting groups adds a log factor)
 *       Space: O(n * k)
 */
class Solution {
    public void groupAnagrams(String[] strs) {
        // Your logic for grouping anagrams goes here
      Map<String, List<String>> map = new HashMap<>();
      for(String str: strs){
        char[] c = str.toCharArray();
        Arrays.sort(c);
        String newStr = new String(c);
        if(map.containsKey(newStr)){
          map.get(newStr).add(str);
        }else{
          List<String> li = new ArrayList<>();
          li.add(str);
          map.put(newStr, li);
        }
      }
      List<List<String>> result = new ArrayList<>(map.values());
      for(List<String> group: result){
        Collections.sort(group);
      }
      result.sort(Comparator.comparing(group -> group.get(0)));
      
      for(List<String> group: result){
        for(String anagram: group){
          System.out.print(anagram);
          System.out.print(" ");
        }
        System.out.println("");
      }
    }
}

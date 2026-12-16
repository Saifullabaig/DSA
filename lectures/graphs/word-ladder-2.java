/**
 * Problem: Word Ladder II (https://leetcode.com/problems/word-ladder-ii/)
 * Approach: BFS over whole paths (each queue entry is a sequence of words). When the BFS moves to a
 *           new level, the words used on the previous level are removed from the dictionary, so a
 *           word can still appear in several shortest paths of the same length but never in a
 *           longer path. Every path that ends at endWord with the shortest length is collected.
 * Time: exponential in the worst case (it stores every shortest path), about O(N * L * 26) per
 *       level for generating neighbours  Space: O(number of paths * path length)
 */
class Solution {
    public List<List<String>> findLadders(String beginWord, String endWord, List<String> wordList) {
        Set<String> st = new HashSet<>();
        int len = wordList.size();
        for(int i=0;i<len;i++){
            st.add(wordList.get(i));
        }
        Queue<ArrayList<String>> q = new LinkedList<>();
        ArrayList<String> ls = new ArrayList<>();
        ls.add(beginWord);
        q.add(ls);
        List<String> usedOnLevel = new ArrayList<>();
        usedOnLevel.add(beginWord);
        int level = 0;
        List<List<String>> ans = new ArrayList<>();
        while(!q.isEmpty()){
            ArrayList<String> vec = q.poll();
            // Entered a new BFS level: words used one level up can no longer be on a shortest path
            if(vec.size()>level){
                level++;
                for(String it: usedOnLevel){
                    st.remove(it);
                }
            }

            String word = vec.get(vec.size()-1);
            if(word.equals(endWord)){
                if(ans.size() == 0) ans.add(vec);
                else if(ans.get(0).size() == vec.size()) ans.add(vec);
            }

            for(int i=0;i<word.length();i++){
                for(char ch='a';ch<='z';ch++){
                    char[] replacedCharArr = word.toCharArray();
                    replacedCharArr[i] = ch;
                    String replacedWord = new String(replacedCharArr);
                    if(st.contains(replacedWord)){
                        vec.add(replacedWord);
                        ArrayList<String> temp = new ArrayList<>(vec);
                        q.add(temp);
                        usedOnLevel.add(replacedWord);
                        vec.remove(vec.size()-1);
                    } 
                }
            }
        }
        return ans;
    }
}
//https://leetcode.com/problems/word-ladder-ii/
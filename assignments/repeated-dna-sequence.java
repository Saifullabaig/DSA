/**
 * Problem: Repeated DNA Sequences (https://leetcode.com/problems/repeated-dna-sequences/)
 * Approach: Count every 10-letter substring in a hash map and add it to the result the moment its
 *           count reaches 2, so each repeated sequence is reported once.
 * Time: O(10 * n)  Space: O(10 * n)
 */
class Solution {
    public List<String> findRepeatedDnaSequences(String s) {
        HashMap<String,Integer> map = new HashMap<>();
        ArrayList<String> res = new ArrayList<>();
        for(int i=0;i<s.length()-9;i++){
            String subString = s.substring(i,i+10);
            map.put(subString, map.getOrDefault(subString, 0)+1);
            if(map.get(subString) == 2){
                res.add(subString);
            }
        }
        return res;
    }
}
//https://leetcode.com/problems/repeated-dna-sequences/
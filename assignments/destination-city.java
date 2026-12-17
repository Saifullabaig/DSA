/**
 * Problem: Destination City (https://leetcode.com/problems/destination-city/)
 * Approach: Map each city to its outgoing destination, then follow the path from any start until
 *           reaching a city with no outgoing path; that is the destination.
 * Time: O(n)  Space: O(n)
 */
class Solution {
    public String destCity(List<List<String>> paths) {

        Map<String,String> hm =new HashMap<>();
        for(List<String> path: paths){
            hm.put(path.get(0),path.get(1));
        }

        if(paths==null && paths.size()==0)
            return "";

        String start=paths.get(0).get(0);
        while(hm.containsKey(start)){
            start=hm.get(start);
        }
        return start;
    }
}
//https://leetcode.com/problems/destination-city/
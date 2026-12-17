/**
 * Problem: Simplify Path (https://leetcode.com/problems/simplify-path/)
 * Approach: Split on '/', push real directory names onto a stack, pop on ".." (if possible) and
 *           ignore empty parts and ".". Join what is left with "/" (or return "/" if empty).
 * Time: O(n) apart from insert(0, ...) when rebuilding, which can make it O(n^2)  Space: O(n)
 */
class Solution {
    public String simplifyPath(String path) {
        Stack<String> st = new Stack<>();
        StringBuilder res = new StringBuilder();
        String[] s = path.split("/");
        for(int i=0;i<s.length;i++){
            if(!st.isEmpty() && s[i].equals("..")) st.pop();
            else if(!s[i].equals("") && !s[i].equals(".") && !s[i].equals("..")) st.push(s[i]);
        }

        if(st.isEmpty()){
            return "/";
        }
        while(!st.isEmpty()){
            res.insert(0, st.pop()).insert(0, "/");
        }
        return res.toString();
    }
}
//https://leetcode.com/problems/simplify-path/
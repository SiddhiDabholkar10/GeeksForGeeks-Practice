/**
 * Problem Link : https://practice.geeksforgeeks.org/problems/longest-valid-parentheses5657/1
 * Platform     : GFG
 * Difficulty   : Hard
 */

class Solution {
    public int maxLength(String s) {
        // code here
        int open = 0;
        int close = 0;
        int maxLen = 0;
        for(int i=0;i<s.length();i++){
            if(s.charAt(i) == '(') open++;
            else close ++;
            if(close>open){
                open = 0;
                close = 0;
            } else if(close == open){
                maxLen = Math.max(maxLen, 2*close);
            }
        }
        open = 0;
        close = 0;
        for(int i = s.length()-1;i>=0;i--){
            if(s.charAt(i) == '(') open++;
            else close ++;
            if(open>close){
                open = 0;
                close = 0;
            }else if(open==close){
                maxLen = Math.max(maxLen, 2*close);
            }
        }
        return maxLen;
    }
}

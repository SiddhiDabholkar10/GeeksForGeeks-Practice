/**
 * Problem Link : https://practice.geeksforgeeks.org/problems/longest-distinct-characters-in-string5848/1
 * Platform     : GFG
 * Difficulty   : Medium
 */

class Solution {
    public int longestUniqueSubstr(String s) {
        // code here
        int start = 0;
        int maxLen = 0;
        Map<Character, Integer> freq = new HashMap<>();
        for(int end =0;end<s.length();end++){
            char ch = s.charAt(end);
            freq.put(ch, freq.getOrDefault(ch,0)+1);
            while(freq.get(ch)>1){
                freq.put(s.charAt(start),freq.get(s.charAt(start))-1);
                start++;
            }
            maxLen = Math.max(maxLen, end-start+1);
        }
        return maxLen;
    }
}

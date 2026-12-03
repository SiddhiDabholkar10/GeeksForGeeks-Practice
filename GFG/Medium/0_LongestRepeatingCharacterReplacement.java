/**
 * Problem Link : https://practice.geeksforgeeks.org/problems/longest-repeating-character-replacement/1
 * Platform     : GFG
 * Difficulty   : Medium
 */

class Solution {
    public int longestSubstr(String s, int k) {
        // code here
        //current length - maxf <= k
        int start =0;
        int maxLen =0;
        int maxF = 0;
        int[] freq = new int[26];
        for(int end=0;end<s.length();end++){
            int ch = s.charAt(end) - 'A';
            freq[ch]++;
            maxF = Math.max(maxF, freq[ch]);
            //Not Valid window
            if((end-start+1)-maxF>k){
                int start_ch = s.charAt(start)-'A';
                freq[start_ch]--;
                start++;
            }
            maxLen = Math.max(maxLen, (end-start+1));
        }
        
        return maxLen;
    }
}


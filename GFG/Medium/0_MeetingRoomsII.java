/**
 * Problem Link : https://practice.geeksforgeeks.org/problems/attend-all-meetings-ii/1
 * Platform     : GFG
 * Difficulty   : Medium
 */

class Solution {
    public int minMeetingRooms(int[] start, int[] end) {
        // code here
        Arrays.sort(start);
        Arrays.sort(end);
        int s=0;
        int n = start.length;
        int e=0;
        int res = 0;
        int count = 0;
        while(s<n){
            if(start[s]<end[e]){
                s++;
                count++;
            }
            else{
                e++;
                count--;
            }
            res = Math.max(res,count);
        }
        return res;
        
    }
}

/**
 * Problem Link : https://practice.geeksforgeeks.org/problems/non-overlapping-intervals/1
 * Platform     : GFG
 * Difficulty   : Medium
 */

class Solution {
    public int minRemoval(int intervals[][]) {
        // code here
        if(intervals.length <=1) return 0;
        Arrays.sort(intervals, (a,b) -> Integer.compare(a[1],b[1]));
       
        int lastEnded = intervals[0][1];
        int count = 0;
        for(int i=1;i<intervals.length;i++){
            if(intervals[i][0] >= lastEnded){
                lastEnded = intervals[i][1];
            }else{
                count++;
            }
        }
        return count;
        
    }
}

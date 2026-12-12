/**
 * Problem Link : https://practice.geeksforgeeks.org/problems/square-root/1
 * Platform     : GFG
 * Difficulty   : Easy
 */

class Solution {
    int floorSqrt(int n) {
        // code here
        int root =  (int) Math.exp(0.5*Math.log(n));
        if((root+1)*(root+1) <=n){
            root++;
        }
        return root;
    }
}

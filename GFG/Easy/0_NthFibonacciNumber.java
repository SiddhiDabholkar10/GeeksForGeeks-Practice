/**
 * Problem Link : https://practice.geeksforgeeks.org/problems/nth-fibonacci-number1335/1
 * Platform     : GFG
 * Difficulty   : Easy
 */

class Solution {
    public int nthFibonacci(int n) {
        // code here
        if(n==0) return 0;
        if (n==1) return 1;
        int last = nthFibonacci(n-1);
        int slast = nthFibonacci(n-2);
        return slast + last;
        
    }
}

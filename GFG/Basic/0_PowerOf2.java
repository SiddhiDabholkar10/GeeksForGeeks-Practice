/**
 * Problem Link : https://practice.geeksforgeeks.org/problems/power-of-2-1587115620/1
 * Platform     : GFG
 * Difficulty   : Basic
 */



// User function Template for Java

class Solution {
    // Function to check if given number n is a power of two.
    public static boolean isPowerofTwo(int n) {
        // code here
        
          if (n <= 0) return false;
         return (n & (n - 1)) == 0;
    }
}

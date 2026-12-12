/**
 * Problem Link : https://practice.geeksforgeeks.org/problems/count-digits-in-given-number-n-which-divide-n3331/1
 * Platform     : GFG
 * Difficulty   : Medium
 */



// User function Template for Java

class Solution {
    static int evenlyDivides(int n) {
        // code here
         int cnt = (int) (Math.log10(n) + 1);

        // The expression (int)(Math.log10(n) + 1)
        // calculates the number of digits in 'n'
        // and casts it to an integer.

        // Adding 1 to the result accounts
        // for the case when 'n' is a power of 10,
        // ensuring that the count is correct.

        // Finally, the result is cast
        // to an integer to ensure it is rounded
        // down to the nearest whole number.

        // Return the count of digits in 'n'.
        return cnt;
    }
   
}

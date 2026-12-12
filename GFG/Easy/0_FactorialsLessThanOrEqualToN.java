/**
 * Problem Link : https://practice.geeksforgeeks.org/problems/find-all-factorial-numbers-less-than-or-equal-to-n3548/1
 * Platform     : GFG
 * Difficulty   : Easy
 */



// User function Template for Java
class Solution {
    static ArrayList<Long> factorialNumbers(long n) {
        // code here
        ArrayList<Long> arr = new ArrayList<>();
        long i =1;
        long fact =1 ;
        while(fact<=n){
            arr.add(fact);
            i++;
            fact = fact * i;
        }
        return arr;
    }
}

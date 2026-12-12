/**
 * Problem Link : https://practice.geeksforgeeks.org/problems/gcd-of-two-numbers3459/1
 * Platform     : GFG
 * Difficulty   : Basic
 */

class Solution {
    public static int gcd(int a, int b) {
        // code here
        while(a>0 && b>0){
            if(a>b){
                a = a%b;
            }else{
                b = b%a;
            }
            
        }
        if(a==0) return b;
        return a;
        
    }
}

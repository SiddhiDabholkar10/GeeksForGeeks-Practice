/**
 * Problem Link : https://practice.geeksforgeeks.org/problems/all-divisors-of-a-number/1
 * Platform     : GFG
 * Difficulty   : Easy
 */

class Solution {
    public ArrayList<Integer> getDivisors(int n) {
        // code here
        ArrayList<Integer> divisors = new ArrayList<>();
        int sqrt_N = (int) Math.sqrt(n);
        for(int i= 1;i<=sqrt_N;i++){
            
            if(n%i == 0){
                divisors.add(i);
                if(i != n/i){
                    divisors.add(n/i);
                }
            }
        }
        Collections.sort(divisors);
        return divisors;
        
    }
}

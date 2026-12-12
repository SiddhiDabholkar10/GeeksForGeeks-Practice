/**
 * Problem Link : https://practice.geeksforgeeks.org/problems/move-all-zeroes-to-end-of-array0751/1
 * Platform     : GFG
 * Difficulty   : Easy
 */

class Solution {
    void pushZerosToEnd(int[] arr) {
        // code here
        int n = arr.length;
        int k = 0;
        for(int i=0;i<n;i++){
            if(arr[i] != 0){
                arr[k] = arr[i];
                k++;
            }
        }
        while(k<n){
            arr[k] = 0;
            k++;
        }
    }
}

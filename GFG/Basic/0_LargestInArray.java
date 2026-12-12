/**
 * Problem Link : https://practice.geeksforgeeks.org/problems/largest-element-in-array4009/1
 * Platform     : GFG
 * Difficulty   : Basic
 */




class Solution {
    public static int largest(int[] arr) {
        // code here
        if(arr.length==1){
            return arr[0];
        }
        int largest = arr[0];
        int i = 1;
        while(i<arr.length){
            if(arr[i]> largest){
                largest = arr[i];
                
            }
            i++;
        }
        return largest;
    }
}

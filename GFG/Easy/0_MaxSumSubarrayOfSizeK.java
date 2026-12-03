/**
 * Problem Link : https://practice.geeksforgeeks.org/problems/max-sum-subarray-of-size-k5313/1
 * Platform     : GFG
 * Difficulty   : Easy
 */

class Solution {
    public int maxSubarraySum(int[] arr, int k) {
        // Code here
        int windowSum = 0;
        int maxSum = 0;
        int start = 0;
        for(int end =0;end<arr.length;end++){
            windowSum += arr[end];
            if(end-start+1 == k){
                maxSum = Math.max(maxSum, windowSum);
                windowSum -= arr[start];
                start++;
            }
        }
        return maxSum;
    }
}

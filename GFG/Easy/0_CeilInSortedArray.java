/**
 * Problem Link : https://practice.geeksforgeeks.org/problems/ceil-in-a-sorted-array/1
 * Platform     : GFG
 * Difficulty   : Easy
 */

class Solution {
    public int findCeil(int[] arr, int x) {
        // code here
        int low =0;
        int high = arr.length-1;
        int ans =-1;
        while(low<=high){
            int mid =(low+high)/2;
            
            if(arr[mid]>=x){
                ans = mid;
                high=mid-1;
                
            }
            else{
                low=mid+1;
            }
        }
        return ans;
        
        
    }
}

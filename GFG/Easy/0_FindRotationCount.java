/**
 * Problem Link : https://practice.geeksforgeeks.org/problems/rotation4723/1
 * Platform     : GFG
 * Difficulty   : Easy
 */

class Solution {
    public int findKRotation(int arr[]) {
        // Code here
        int low = 0;
        int high = arr.length-1;
        int min = Integer.MAX_VALUE;
        int index = -1;
        while(low<=high){
            int mid = (low+high)/2;
            if(arr[low]<=arr[mid]){
                //left side is sorted
                if(arr[low]<=min){
                    min = arr[low];
                    index = low;
                }
                low = mid+1;
            }
            else{
                //right is sorted
                if(arr[mid]<=min){
                    min = arr[mid];
                    index = mid;
                }
                high = mid-1;
            }
        }
        return index;
    }
}

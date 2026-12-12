/**
 * Problem Link : https://practice.geeksforgeeks.org/problems/sort-an-array-of-0s-1s-and-2s4231/1
 * Platform     : GFG
 * Difficulty   : Medium
 */

class Solution {
    public void sort012(int[] arr) {
        // code here
        int low = 0; 
        int high = arr.length-1;
        int mid = 0;
        while(mid<= high){
            if(arr[mid] == 0){
                int temp = arr[low];
                arr[low] = arr[mid];
                arr[mid] = temp;
                low++;
                mid++;
            }
            else if(arr[mid] == 1){
                mid++;
            }
            else{
                int temp = arr[high];
                arr[high] = arr[mid];
                arr[mid] = temp;
                high--;
            }
        }
    }
}

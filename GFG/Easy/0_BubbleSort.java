/**
 * Problem Link : https://practice.geeksforgeeks.org/problems/bubble-sort/1
 * Platform     : GFG
 * Difficulty   : Easy
 */

// User function Template for Java

class Solution {
    // Function to sort the array using bubble sort algorithm.
    public static void bubbleSort(int arr[]) {
        // code here
        int n = arr.length;
        for(int i=n-1;i>=0;i--){
            int didSwap =0;
            for(int j =0;j<=i-1;j++){
                if(arr[j]>arr[j+1]){
                    int temp = arr[j];
                    arr[j] = arr[j+1];
                    arr[j+1] = temp;
                    didSwap = 1;
                    
                }
            }
            if(didSwap == 0){
                break;
            }
        }
    }
}

/**
 * Problem Link : https://practice.geeksforgeeks.org/problems/quick-sort/1
 * Platform     : GFG
 * Difficulty   : Medium
 */



class Solution {
    // Function to sort an array using quick sort algorithm.
    static void quickSort(int arr[], int low, int high) {
        // code here
        if(low<high){
            int partition_index = partition(arr,low,high);
        quickSort(arr,low, partition_index-1);
        quickSort(arr,partition_index+1,high);
        }
        
        
        
    }

    static int partition(int arr[], int low, int high) {
        // your code here
        
        
        int pivot = arr[low];
        int i = low;
        int j = high;
        while(i<j){
            while(arr[i]<= pivot && i<high){
                i++;
            }
            while(arr[j]>pivot && j>low){
                j--;
            }
            if(i<j){
                int temp = arr[i];
                arr[i] = arr[j];
                arr[j] = temp;
            }
        }
        arr[low] = arr[j];
        arr[j] = pivot;
        return j;
    }
}

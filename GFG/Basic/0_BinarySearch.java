/**
 * Problem Link : https://practice.geeksforgeeks.org/problems/who-will-win-1587115621/1
 * Platform     : GFG
 * Difficulty   : Basic
 */



class Solution {
    static boolean searchInSorted(int arr[], int k) {
        // Your code here
        int left = 0;
        int right = arr.length - 1;
        while(left<=right){
            if (arr[left] == k) return true;
            if (arr[right] == k) return true;
            left ++;
            right --;
        }
        return false;
    }
}

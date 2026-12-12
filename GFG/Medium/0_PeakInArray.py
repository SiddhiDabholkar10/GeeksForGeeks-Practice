"""
Problem Link : https://practice.geeksforgeeks.org/problems/peak-element/1
Platform     : GFG
Difficulty   : Medium
"""

class Solution:   
    def peakElement(self, arr):
        # Code here
        n = len(arr);
        if(n==0):
            return -1;
        elif(n==1):
            return 0;
        elif(arr[0] > arr[1]):
            return 0;
        elif(arr[n-1]> arr[n-2]):
            return n-1;
        else:
            low = 1;
            high = n-2;
            while(low<=high):
                mid = (low+high)//2;
                if(arr[mid]> arr[mid-1] and arr[mid]> arr[mid+1]):
                    return mid;
                elif(arr[mid]<arr[mid+1]):
                    low = mid+1;
                else:
                    high = mid-1;
        return -1;

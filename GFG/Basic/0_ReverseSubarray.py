"""
Problem Link : https://practice.geeksforgeeks.org/problems/reverse-sub-array5620/1
Platform     : GFG
Difficulty   : Basic
"""

#User function Template for python3
class Solution:

    def reverseSubArray(self,arr, n, l, r):
        # code here
        l-=1
        r-=1
        while(l<r):
            arr[l],arr[r]=arr[r],arr[l]
            l+=1
            r-=1

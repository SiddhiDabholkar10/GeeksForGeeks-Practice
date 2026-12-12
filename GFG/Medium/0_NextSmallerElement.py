"""
Problem Link : https://practice.geeksforgeeks.org/problems/immediate-smaller-element1142/1
Platform     : GFG
Difficulty   : Medium
"""

#User function Template for python3
class Solution:

    def immediateSmaller(self,arr,n):
        # code here
        for i in range(0,n-1):
            if (arr[i]>arr[i+1]):
                arr[i]=arr[i+1]
            else:
                arr[i]= -1
        arr[n-1]=-1

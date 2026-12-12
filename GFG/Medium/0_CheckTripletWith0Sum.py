"""
Problem Link : https://practice.geeksforgeeks.org/problems/find-triplets-with-zero-sum/1
Platform     : GFG
Difficulty   : Medium
"""

#User function Template for python3

class Solution:
    #Function to find triplets with zero sum.    
    def findTriplets(self, arr, n):
        #code here
        for i in range (0,n-2):
            for j in range(i+1,n-1):
                for k in range (j+1,n):
                    if arr[i] + arr[j] + arr[k] == 0:
                        return 1
        return 0

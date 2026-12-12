"""
Problem Link : https://practice.geeksforgeeks.org/problems/minimum-difference-among-k5805/1
Platform     : GFG
Difficulty   : Easy
"""

#User function Template for python3

import sys
class Solution:
    def minDiff(self,arr,N,K):
        arr.sort()
        res = sys.maxsize
        for i in range(n-k+1):
            res = int(min(res,arr[i+k-1]-arr[i]))
        return res

"""
Problem Link : https://practice.geeksforgeeks.org/problems/key-pair5616/1
Platform     : GFG
Difficulty   : Easy
"""

#User function Template for python3
class Solution:
    def hasArrayTwoCandidates(self,arr, n, x):
        # code here
        s = set()
        for i in range(n):
            temp = x-arr[i]
            if(temp in s):
                return True
            else:
                s.add(arr[i])
        return False

"""
Problem Link : https://practice.geeksforgeeks.org/problems/index-of-an-extra-element/1
Platform     : GFG
Difficulty   : Easy
"""

class Solution:
    def findExtra(self,a,b,n):
        #add code here
        for i in range(n-1):
            if a[i] != b[i]:
                return i
        return n-1

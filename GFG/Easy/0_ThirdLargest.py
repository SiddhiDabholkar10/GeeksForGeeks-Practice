"""
Problem Link : https://practice.geeksforgeeks.org/problems/third-largest-element/1
Platform     : GFG
Difficulty   : Easy
"""

class Solution:
    def thirdLargest(self,a, n):
        # code here
        if(n<3):
            return -1
        a.sort()
        return(a[n-3])

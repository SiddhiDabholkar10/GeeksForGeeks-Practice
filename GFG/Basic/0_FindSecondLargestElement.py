"""
Problem Link : https://practice.geeksforgeeks.org/problems/find-second-largest-element2406/1
Platform     : GFG
Difficulty   : Basic
"""


class Solution:
    def print2largest(self,A,N): 
        #code here
        A.sort(reverse = True)
        for i in A:
            if i < A[0]:
                return i
        return -1

"""
Problem Link : https://practice.geeksforgeeks.org/problems/elements-in-the-range2834/1
Platform     : GFG
Difficulty   : Basic
"""

class Solution:
    def check_elements(self, arr, n, A, B):
        # Your code goes here
        new=[]
        for i in range (A,B+1):
            new.append(i)
        for i in new:
            if(i not in arr):
                return False
        return True

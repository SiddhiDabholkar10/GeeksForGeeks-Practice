"""
Problem Link : https://practice.geeksforgeeks.org/problems/find-the-odd-occurence4820/1
Platform     : GFG
Difficulty   : Basic
"""

#User function Template for python3

class Solution:
    def getOddOccurrence(self, arr, n):
        # code here 
        result=0
        for i in range(0,n):
            result = result ^ arr[i]
        return result

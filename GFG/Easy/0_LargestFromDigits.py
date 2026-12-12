"""
Problem Link : https://practice.geeksforgeeks.org/problems/form-largest-number-from-digits5430/1
Platform     : GFG
Difficulty   : Easy
"""

#User function Template for python3

class Solution:
    def MaxNumber(self, arr, n):
        #code here.
        arr.sort(reverse=True)
        string=""
        for i in arr:
            string+=str(i)
        return string

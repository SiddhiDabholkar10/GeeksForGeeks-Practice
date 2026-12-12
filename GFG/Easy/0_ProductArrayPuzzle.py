"""
Problem Link : https://practice.geeksforgeeks.org/problems/product-array-puzzle4525/1
Platform     : GFG
Difficulty   : Easy
"""

#User function Template for python3

class Solution:
    def productExceptSelf(self, nums, n):
        #code here
        P = [1] * n
        product = 1
        for i in range(n):
            P[i] = product
            product = (product * nums[i])
        product = 1
        for i in range(n - 1, -1, -1):
            P[i] =(P[i] * product)
            product = (product * nums[i])
        return P

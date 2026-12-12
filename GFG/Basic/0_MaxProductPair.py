"""
Problem Link : https://practice.geeksforgeeks.org/problems/maximum-product-of-two-numbers2730/1
Platform     : GFG
Difficulty   : Basic
"""

#User function Template for python3
class Solution:

    def maxProduct(self,arr, n):
        # code here
        arr.sort(reverse=True)
        return (arr[0]*arr[1])

"""
Problem Link : https://practice.geeksforgeeks.org/problems/stock-buy-and-sell-1587115621/1
Platform     : GFG
Difficulty   : Medium
"""

#User function template for Python

class Solution:
    #Function to find the days of buying and selling stock for max profit.
    def stockBuySell(self, A, n):
        #code here
        l = []
        for i in range(n-1):
            if A[i] < A[i+1]:
                l.append((i, i+1))
        return l

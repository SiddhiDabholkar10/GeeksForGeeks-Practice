"""
Problem Link : https://practice.geeksforgeeks.org/problems/sum-of-all-divisors-from-1-to-n4738/1
Platform     : GFG
Difficulty   : Easy
"""

class Solution:
    def sumOfDivisors(self, n):
        #code here 
        total_sum = 0
        for d in range(1, n + 1):
            total_sum += d * (n // d)
        return total_sum

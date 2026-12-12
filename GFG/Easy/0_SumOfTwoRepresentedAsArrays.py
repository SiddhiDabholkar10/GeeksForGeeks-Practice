"""
Problem Link : https://practice.geeksforgeeks.org/problems/add-two-numbers-represented-by-two-arrays2408/1
Platform     : GFG
Difficulty   : Easy
"""

#User function Template for python3
class Solution:

    def findSum(self,a, b):
        # code here
        # Converting integer list to string list
        res_a = int("".join(map(str, a)))
        res_b = int("".join(map(str, b)))
        res = res_a + res_b
        return str(res)

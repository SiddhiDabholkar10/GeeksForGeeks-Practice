"""
Problem Link : https://practice.geeksforgeeks.org/problems/professor-and-parties2000/1
Platform     : GFG
Difficulty   : Easy
"""

#User function Template for python3

class Solution:
    def PartyType(self, a, n):
        # Your code goes here
        if len(a) == len(set(a)):
            return "GIRLS"
        else:
            return "BOYS"

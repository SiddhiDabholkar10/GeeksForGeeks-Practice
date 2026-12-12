"""
Problem Link : https://practice.geeksforgeeks.org/problems/pythagorean-triplet3018/1
Platform     : GFG
Difficulty   : Medium
"""

#User function Template for python3
class Solution:

    def checkTriplet(self,arr, n):
        # code here
        square_set = [x**2 for x in set(arr)]
        values = dict()
        for y in square_set:
            values[y] = True
            
        for i in range(len(square_set)):
            for j in range(i+1,len(square_set)):
                if(square_set[i] + square_set[j]) in values:
                    return True
        return False

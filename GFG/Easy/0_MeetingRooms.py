"""
Problem Link : https://practice.geeksforgeeks.org/problems/attend-all-meetings/1
Platform     : GFG
Difficulty   : Easy
"""

class Solution:
    def canAttend(self, arr: list[list[int]]) -> bool:
        # code here
        arr.sort(key = lambda arr : arr[0])
        for i in range (1, len(arr)):
            if(arr[i][0] < arr[i-1][1]):
                return False
        return True

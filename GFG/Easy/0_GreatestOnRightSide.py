"""
Problem Link : https://practice.geeksforgeeks.org/problems/greater-on-right-side4305/1
Platform     : GFG
Difficulty   : Easy
"""

#User function Template for python3
class Solution:

    def nextGreatest(self,arr, n):
        # code  here
        max = arr[-1]
        for i in range(-1, -n-1, -1):
            if i == -1:
                arr[i] = -1
            else:
                if arr[i] < max:
                    arr[i] = max
                if arr[i] > max:
                    max, arr[i] = arr[i], max

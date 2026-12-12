"""
Problem Link : https://practice.geeksforgeeks.org/problems/find-the-median0527/1
Platform     : GFG
Difficulty   : Basic
"""

class Solution:
    def findMedian(self, arr):
        #code here.
        if not arr:
                raise ValueError("Array cannot be empty")

        sorted_arr = sorted(arr)
        n = len(sorted_arr)
        mid = n // 2

        if n % 2 == 1:
            return sorted_arr[mid]
        else:
            return (sorted_arr[mid - 1] + sorted_arr[mid]) / 2.0

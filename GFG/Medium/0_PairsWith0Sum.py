"""
Problem Link : https://practice.geeksforgeeks.org/problems/count-pairs-with-given-sum5022/1
Platform     : GFG
Difficulty   : Medium
"""

#User function Template for python3
import sys
class Solution:
    def getPairsCount(self, arr, n, k):
        # code here
        map_dict= {}
        count = 0
        for i in range(n):
            if k - arr[i] in map_dict:
                count += map_dict[k - arr[i]]
            if arr[i] in map_dict:
                map_dict[arr[i]] += 1
            else:
                map_dict[arr[i]] = 1
        return count

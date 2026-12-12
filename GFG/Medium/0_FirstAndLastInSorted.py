"""
Problem Link : https://practice.geeksforgeeks.org/problems/first-and-last-occurrences-of-x3116/1
Platform     : GFG
Difficulty   : Medium
"""

#User function Template for python3


def find(arr,n,x):
    # code here
    if x not in arr:
        return -1,-1
    else:
        res1 = arr.index(x)
        res2 = len(arr) - 1 - arr[::-1].index(x)
        return res1, res2

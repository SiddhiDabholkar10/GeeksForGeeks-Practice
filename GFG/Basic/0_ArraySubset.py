"""
Problem Link : https://practice.geeksforgeeks.org/problems/array-subset-of-another-array2317/1
Platform     : GFG
Difficulty   : Basic
"""

#User function Template for python3

def isSubset( a1, a2, n, m):
    
    for item in a2:
        if (item not in a1):
            return "No"
    return "Yes"

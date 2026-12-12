"""
Problem Link : https://practice.geeksforgeeks.org/problems/minimum-distance-between-two-numbers/1
Platform     : GFG
Difficulty   : Easy
"""



class Solution:
    def minDist(self, arr, n, x, y):
        # Code here
        x_ind = []
        for i in range(n):
            if arr[i]==x:
                x_ind.append(i)
        y_ind = []
        for i in range(n):
            if arr[i]==y:
                y_ind.append(i)
        xyind=[]
        for x in x_ind:
            for y in y_ind:
                xyind.append(abs(x-y))
        if len(xyind):
            return(min(xyind))
        else:
            return(-1)

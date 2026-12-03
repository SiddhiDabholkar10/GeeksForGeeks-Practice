"""
Problem Link : https://practice.geeksforgeeks.org/problems/trapping-rain-water-1587115621/1
Platform     : GFG
Difficulty   : Hard
"""

class Solution:
    def maxWater(self, arr):
        # code here
        lMax = 0
        rMax = 0
        total = 0
        l = 0
        r = len(arr) - 1
        while(l<r):
            if(arr[l]<=arr[r]):
                if(lMax > arr[l]):
                    total += lMax - arr[l];
                else:
                    lMax = arr[l]
                l+=1
            else:
                if(rMax > arr[r]):
                    total += rMax - arr[r]
                else:
                    rMax = arr[r]
                r-=1
        return total

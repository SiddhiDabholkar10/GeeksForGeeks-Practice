"""
Problem Link : https://practice.geeksforgeeks.org/problems/maximum-repeating-number4858/1
Platform     : GFG
Difficulty   : Easy
"""

#User function Template for python3
class Solution:

    def maxRepeating(self,arr, n, k):
        # code here
        temp=[0]*k
        i=0
        while(i<n):
            temp[arr[i]] += 1
            i+=1
        maxi = max(temp)
        for i in range (0,k):
            if(temp[i] == maxi):
                return i

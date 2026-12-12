"""
Problem Link : https://practice.geeksforgeeks.org/problems/first-repeating-element4018/1
Platform     : GFG
Difficulty   : Easy
"""

#User function Template for python3

class Solution:
    #Function to return the position of the first repeating element.
    def firstRepeated(self,arr, n):
        d = {}
        for i in arr:
            if i in d:
                d[i]+=1
            else:
                d[i] = 1
        for i in range(len(d)) :
            if d[arr[i]]>=2:
                return i+1
        return -1        
        
        #arr : given array
        #n : size of the array

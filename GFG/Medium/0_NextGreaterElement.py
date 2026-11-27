"""
Problem Link : https://practice.geeksforgeeks.org/problems/next-larger-element-1587115620/1
Platform     : GFG
Difficulty   : Medium
"""

class Solution:
    def nextLargerElement(self, arr):
        # code here
        stack = []   #keeps indexs
        result = [-1]*len(arr)
        for i in range (len(arr)):
            while(stack and arr[i] > arr[stack[-1]]):
                index = stack.pop()
                result[index] = arr[i]
            stack.append(i)
        return result
            

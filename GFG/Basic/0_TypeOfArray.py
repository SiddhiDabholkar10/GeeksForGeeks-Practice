"""
Problem Link : https://practice.geeksforgeeks.org/problems/type-of-array4605/1
Platform     : GFG
Difficulty   : Basic
"""

#User function Template for python3

class Solution:
    def maxNtype(self , arr, n):
        #code here.
        result = []
        arr_max= max(arr)
        arr_min = min(arr)
        max_lastindex = len(arr) - 1 - arr[::-1].index(arr_max)
        min_lastindex = res = len(arr) - 1 - arr[::-1].index(arr_min)
        
        if(arr[0]==arr_min and arr[n-1] == arr_max ):
            result.append(1)  #ascending
            
        elif(arr[0]==arr_max and arr[n-1] == arr_min):
            result.append(2)  #descending
            
        elif(arr.index(arr_max) == (min_lastindex+1)):  
            result.append(3)  #descending rotated
            
        
        elif(arr.index(arr_min) == (max_lastindex+1)):  
            result.append(4)  #ascending rotated
            
        result.append(arr_max)
        return result

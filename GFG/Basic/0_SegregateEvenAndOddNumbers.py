"""
Problem Link : https://practice.geeksforgeeks.org/problems/segregate-even-and-odd-numbers4629/1
Platform     : GFG
Difficulty   : Basic
"""

#User function Template for python3
class Solution:

    def segregateEvenOdd(self,arr, n):
        # code here
        even=[]
        odd=[]
        arr.sort()
        for i in range(0,n):
            if(arr[i]%2 == 0):
                even.append(arr[i])
            else:
                odd.append(arr[i])
        even.extend(odd)
        for i in range(0,n):
            arr[i] = even[i]

"""
Problem Link : https://practice.geeksforgeeks.org/problems/array-of-alternate-ve-and-ve-nos1401/1
Platform     : GFG
Difficulty   : Easy
"""

#User function Template for python3



class Solution:
    def arranged(self,a,n):
        #Code here
        positive = []
        negative = []
        result = []
        for i in range (n):
            if a[i]<0:
                negative.append(a[i])
            else:
                positive.append(a[i])
        
        for i in range (n//2):
            result.extend([positive[i],negative[i]])
        return result

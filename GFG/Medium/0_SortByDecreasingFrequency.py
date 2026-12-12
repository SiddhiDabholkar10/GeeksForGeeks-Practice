"""
Problem Link : https://practice.geeksforgeeks.org/problems/sorting-elements-of-an-array-by-frequency-1587115621/1
Platform     : GFG
Difficulty   : Medium
"""

#User function Template for python3
 
class Solution:
   
    #Function to sort the array according to frequency of elements.
    def sortByFreq(self,a,n):
        #code here
        li = []
        out = []
        d = dict()
        for i in a:
            d[i] = d.get(i, 0) + 1
            
           
        comp = lambda kv: (-kv[1], kv[0])
        p = sorted(d.items(), key=comp)
        for k, val in p:
            for i in range (val):
                out.append(k)
        return out

"""
Problem Link : https://practice.geeksforgeeks.org/problems/find-the-smallest-and-second-smallest-element-in-an-array3226/1
Platform     : GFG
Difficulty   : Easy
"""

#User function Template for python3

def minAnd2ndMin( a, n):
    #code here
    a.sort()
    smallest= a[0]
    sec_smallest = -1
    i=0
    
    while(i<n):
        if(a[i]!=smallest):
            sec_smallest = a[i]
            break
        i+=1
    
    if sec_smallest == -1:
        return -1,-1
        
    else:
        
        return smallest,sec_smallest

"""
Problem Link : https://practice.geeksforgeeks.org/problems/missing-number4257/1
Platform     : GFG
Difficulty   : Easy
"""

#User function Template for python3

def missingNumber( A, N):
     # Your code goes here
     
     answer = int((N*(N+1)/2) - sum(A))
     return answer

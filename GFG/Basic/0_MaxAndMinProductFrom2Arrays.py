"""
Problem Link : https://practice.geeksforgeeks.org/problems/product-of-maximum-in-first-array-and-minimum-in-second3943/1
Platform     : GFG
Difficulty   : Basic
"""

#User function Template for python3

def find_multiplication (arr, brr, n, m) : 
    #Complete the function
    return (max(arr)*min(brr))




#{ 
#  Driver Code Starts
#Initial Template for Python 3

    
    
for _ in range(0,int(input())):
    n = int(input())
    arr = list(map(int,input().strip().split()))
    m = int(input())
    brr = list(map(int,input().strip().split()))
    res = find_multiplication(arr, brr, n, m)
    print(res)






# } Driver Code Ends

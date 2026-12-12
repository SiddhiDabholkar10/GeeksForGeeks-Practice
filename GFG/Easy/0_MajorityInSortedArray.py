"""
Problem Link : https://practice.geeksforgeeks.org/problems/find-duplicates-under-given-constraints0856/1
Platform     : GFG
Difficulty   : Easy
"""

t=int(input())
for i in range (t):
    arr=list(map(int,input().strip().split()))
    for i in range(10):
        if arr[i]==arr[i+1]:
            print(arr[i])
            break

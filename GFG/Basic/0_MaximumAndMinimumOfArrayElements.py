"""
Problem Link : https://practice.geeksforgeeks.org/problems/maximum-and-minimum-of-array-elements/1
Platform     : GFG
Difficulty   : Basic
"""

if __name__ == "__main__":
    
    t = int(input())
    for i in range(t):
        
        n = int(input())
        arr = [int(x) for x in input().split()[:n]]
        maxNum = arr[0]
        minNum = arr[0]
        
        for j in range(n):
            if arr[j] > maxNum:
                maxNum = arr[j]
            if arr[j] < minNum:
                minNum = arr[j]
        
        print(maxNum, minNum)

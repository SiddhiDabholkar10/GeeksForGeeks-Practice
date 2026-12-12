"""
Problem Link : https://practice.geeksforgeeks.org/problems/k-largest-elements4206/1
Platform     : GFG
Difficulty   : Medium
"""

#User function Template for python3
class Solution:

    def kLargest(self,arr, n, k):
        # code here
        temp=[]
        arr=sorted(arr)
        arr.reverse()
        for i in range(k):
            temp.append(arr[i])
        return temp
            
            
            


#{ 
#  Driver Code Starts
#Initial Template for Python 3


if __name__ == '__main__':
    tc = int(input())
    while tc > 0:
        n, k = list(map(int, input().strip().split()))
        arr = list(map(int, input().strip().split()))
        ob = Solution()
        ans = ob.kLargest(arr, n, k)
        for x in ans:
            print(x, end=" ")
        print()
        tc -= 1

# } Driver Code Ends

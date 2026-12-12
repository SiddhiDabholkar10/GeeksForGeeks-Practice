"""
Problem Link : https://practice.geeksforgeeks.org/problems/maximum-value-in-a-bitonic-array3001/1
Platform     : GFG
Difficulty   : Easy
"""

#User function Template for python3
class Solution:

    def findMaximum(self,arr, n):
        # code here
        return max(arr)







#{ 
#  Driver Code Starts
#Initial Template for Python 3





if __name__ == '__main__':
    tc = int(input())
    while tc > 0:
        n = int(input())
        arr = list(map(int, input().strip().split()))
        ob = Solution()
        ans = ob.findMaximum(arr, n)
        print(ans)
        tc -= 1

# } Driver Code Ends

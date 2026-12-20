"""
Problem Link : https://practice.geeksforgeeks.org/problems/kth-element-in-matrix/1
Platform     : GFG
Difficulty   : Medium
"""

class Solution:
    def countEqualOrLess(self,mat,target):
        count = 0
        n = len(mat)
        row = n-1
        col = 0
        while(row>=0 and col<n):
            if(mat[row][col] <= target):
                count += row + 1
                col +=1
            else:
                row -=1
        return count
                
        
    def kthSmallest(self, mat, k):
        # code here
        n = len(mat)
        right = mat[n-1][n-1]
        left = mat[0][0]
        while(left<=right):
            mid = (left+right)//2
            count = self.countEqualOrLess(mat, mid)
            if(count >= k):
                #this number has too many smaller than it - we need to move to smaller number
                right = mid - 1
            else:
                left = mid + 1
        return left

"""
Problem Link : https://practice.geeksforgeeks.org/problems/allocate-minimum-number-of-pages0937/1
Platform     : GFG
Difficulty   : Medium
"""

class Solution:
    def countBooks(self, arr, pages_allowed):
        books = 1
        pagesCount = 0
        for num in arr:
            if(pagesCount + num <= pages_allowed):
                pagesCount+=num
            else:
                books+=1
                pagesCount = num
        return books
    def findPages(self, arr, k):
        if(k > len(arr)):
            return -1
        low = max(arr)
        high = sum(arr)
        while(low<=high):
            mid = (low+high)//2
            book_count = self.countBooks(arr,mid)
            if(book_count>k):
                low = mid+1
            else:
                high = mid-1
            
            
        return low
        # code here

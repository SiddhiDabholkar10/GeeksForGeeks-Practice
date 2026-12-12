"""
Problem Link : https://practice.geeksforgeeks.org/problems/search-pattern0205/1
Platform     : GFG
Difficulty   : Hard
"""

#User function Template for python3
class Solution:
    def search(self, text, pat):
        # code here
        if(len(pat)>len(text)):
            return 0
        t = text.count(pat)
        if(t!=0):
            return 1
        return 0

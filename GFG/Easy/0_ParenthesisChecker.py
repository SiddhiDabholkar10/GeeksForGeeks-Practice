"""
Problem Link : https://practice.geeksforgeeks.org/problems/parenthesis-checker2744/1
Platform     : GFG
Difficulty   : Easy
"""

class Solution:
    def isBalanced(self, s):
        # code here
        stack = []
        map={')':'(', '}':'{', ']':'['}
        for c in s:
            if c in map:
                if not stack or stack[-1]!=map[c]:
                    return False
                else:
                    stack.pop()
            else:
                stack.append(c)
        return not stack
        

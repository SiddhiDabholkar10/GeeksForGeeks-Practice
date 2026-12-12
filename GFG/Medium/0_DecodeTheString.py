"""
Problem Link : https://practice.geeksforgeeks.org/problems/decode-the-string2444/1
Platform     : GFG
Difficulty   : Medium
"""

class Solution:
    def decodedString(self, s):
        # code here
        stack = []
        for i in range (len(s)):
            if(s[i] != ']'):
                stack.append(s[i])
            else:
                substr = ""
                while(stack[-1]!="["):
                    substr = stack.pop() + substr
                stack.pop();
                digit = ""
                while(stack and stack[-1].isdigit()):
                    digit = stack.pop() + digit
                stack.append(int(digit) * substr)
        return "".join(stack)

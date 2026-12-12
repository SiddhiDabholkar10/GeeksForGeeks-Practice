"""
Problem Link : https://practice.geeksforgeeks.org/problems/pairwise-swap-elements-of-a-linked-list-by-swapping-data/1
Platform     : GFG
Difficulty   : Easy
"""

''' Structure of a Linked List node
class Node:
    def __init__(self, x):
        self.data = x
        self.next = None
'''

class Solution:
    def pairwiseSwap(self, head):
        # code here
        prev = None
        current = head
        while(current and current.next):
            first = current 
            second = first.next
            
            first.next = second.next
            second.next = first
            
            if prev is None: #this is the first pair
                head = second
            else:
                prev.next = second
            
            current = first.next;
            prev = first
        return head

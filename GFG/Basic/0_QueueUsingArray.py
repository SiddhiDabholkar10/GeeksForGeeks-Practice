"""
Problem Link : https://practice.geeksforgeeks.org/problems/implement-queue-using-array/1
Platform     : GFG
Difficulty   : Basic
"""

#User function Template for python3

class MyQueue:
    
    def __init__(self):
        self.q = []
        self.front = 0
        self.rear = 0
    #Function to push an element x in a queue.
    def push(self, x):
         
         #add code here
         self.q.insert(self.rear,x)
         self.rear+=1
     
    #Function to pop an element from queue and return that element.
    def pop(self): 
         
         # add code here
         if len(self.q)==0 or self.front == self.rear:
            return -1
         data = self.q[self.front]
         self.front+=1
         return data

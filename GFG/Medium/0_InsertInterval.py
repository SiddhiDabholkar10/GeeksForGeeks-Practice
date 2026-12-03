"""
Problem Link : https://practice.geeksforgeeks.org/problems/insert-interval-1666733333/1
Platform     : GFG
Difficulty   : Medium
"""

class Solution:
    def insertInterval(self, intervals, newInterval):
        # Code here
        intervals.sort(key = lambda interval: interval[0])
        
        n = len(intervals)
        merged = []
        count = 0
        i=0
        while(i<n and intervals[i][1]<newInterval[0]):
            merged.append(intervals[i])
            i+=1
            count+=1
        while(i<n and  intervals[i][0]<=newInterval[1]):
            newInterval[0] = min(intervals[i][0],newInterval[0])
            newInterval[1] = max(intervals[i][1],newInterval[1])
            i+=1
        merged.append(newInterval)
        count+=1
        while(i<n):
            merged.append(intervals[i])
            i+=1
        return merged
         
        

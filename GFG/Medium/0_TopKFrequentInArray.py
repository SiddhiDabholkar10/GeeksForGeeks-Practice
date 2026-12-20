"""
Problem Link : https://practice.geeksforgeeks.org/problems/top-k-frequent-elements-in-array/1
Platform     : GFG
Difficulty   : Medium
"""

import heapq
class Solution:
    def topKFreq(self, arr, k):
        # Code here
        freqMap = {}
        for num in arr:
            freqMap[num] = freqMap.get(num,0) + 1
        minHeap = []
        for num, freq in freqMap.items():
            if(len(minHeap) < k):
                heapq.heappush(minHeap,(freq,num))
            elif (freq, num) > minHeap[0]:
                heapq.heapreplace(minHeap,(freq,num))
        
        result = []
        while minHeap:
            result.append(heapq.heappop(minHeap)[1])

        return result[::-1]

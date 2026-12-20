/**
 * Problem Link : https://practice.geeksforgeeks.org/problems/kth-largest-element5034/1
 * Platform     : GFG
 * Difficulty   : Medium
 */

class Solution {
    public static int kthLargest(int arr[], int k) {
        // code here
        if(arr.length==0){
            return -1;
        }
        PriorityQueue<Integer> heap = new PriorityQueue<>();
        for (int num: arr){
            if(heap.size()<k){
                heap.offer(num);
            }
            else if(num > heap.peek()){
                heap.poll();
                heap.offer(num);
            }
        }
        return heap.peek();
    }
}

/**
 * Problem Link : https://practice.geeksforgeeks.org/problems/merge-k-sorted-linked-lists/1
 * Platform     : GFG
 * Difficulty   : Medium
 */

/* Linked List Node Structure
class Node {
    int data;
    Node next;
    Node(int x) {
        data = x;
        next = null;
    }
}
*/

class Solution {
    public Node mergeKLists(Node[] arr) {
        // code here
        PriorityQueue<Node> minHeap = new PriorityQueue<>((a,b) -> Integer.compare(a.data,b.data));
        for(Node head: arr){
            if(head!=null) minHeap.offer(head);
        }
        Node dummy = new Node(0);
        Node curr = dummy;
        while(!minHeap.isEmpty()){
            Node smallest = minHeap.poll();
            curr.next = smallest;
            curr = curr.next;
            if(smallest.next != null){
                minHeap.offer(smallest.next);
            }
        }
        return dummy.next;
    }
}

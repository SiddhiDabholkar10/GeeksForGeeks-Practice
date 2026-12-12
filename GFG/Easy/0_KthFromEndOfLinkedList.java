/**
 * Problem Link : https://practice.geeksforgeeks.org/problems/nth-node-from-end-of-linked-list/1
 * Platform     : GFG
 * Difficulty   : Easy
 */

/* Structure of Linked List Node
class Node {
    int data;
    Node next;
    Node(int x) {
        data = x;
        next = null;
    }
} */

class Solution {
    public int getKthFromLast(Node head, int k) {
        // code here
        if (head == null || k <= 0) return -1;
        Node fast = head;
        for(int i=0;i<k;i++){
            if (fast == null) return -1;
            fast = fast.next;
        }
         if (fast == null) return head.data;
        
        Node slow = head;
        while(fast.next!=null){
            slow = slow.next;
            fast=fast.next;
        }
        return slow.next.data;
    }
}

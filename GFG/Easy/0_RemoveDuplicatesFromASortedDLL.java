/**
 * Problem Link : https://practice.geeksforgeeks.org/problems/remove-duplicates-from-a-sorted-doubly-linked-list/1
 * Platform     : GFG
 * Difficulty   : Easy
 */

/*
class Node{
    int data;
    Node next, prev;
    Node(int x){
        this.data = x;
        this.next = null;
        this.prev = null;
    }
}
*/
class Solution {
    Node removeDuplicates(Node head) {
        // Code Here.
        if(head == null || head.next == null){
            return head;
        }
        Node curr = head;
        while(curr!=null && curr.next!=null){
            Node check = curr.next;
            while (check != null && curr.data == check.data) {
            check = check.next;
        }
            curr.next = check;
            if(check!=null){
                 check.prev = curr;
            }
           
            curr = curr.next;
        }
        return head;
        
    }
}

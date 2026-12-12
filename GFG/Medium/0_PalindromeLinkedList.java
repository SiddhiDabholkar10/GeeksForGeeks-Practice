/**
 * Problem Link : https://practice.geeksforgeeks.org/problems/check-if-linked-list-is-pallindrome/1
 * Platform     : GFG
 * Difficulty   : Medium
 */

/*
class Node {
    int data;
    Node next;
L
    Node(int d) {
        data = d;
        next = null;
    }
}*/

class Solution {
    public Node reverseList(Node head){
        if(head == null || head.next == null) return head;
        Node prev = null;
        Node iterator = head;
        while(iterator!=null){
            Node front = iterator.next;
            iterator.next = prev;
            prev = iterator;
            iterator = front;
        }
        return prev;
        
        
    }
    public boolean isPalindrome(Node head) {
        // code here
        if(head==null || head.next==null) return true;
        Node slow = head;
        Node fast = head;
        while(fast.next != null && fast.next.next!=null){
            slow = slow.next;
            fast = fast.next.next;
        }
        Node secondHead = reverseList(slow.next);
        Node firstHead = head;
        while(secondHead!=null){
            if(firstHead.data != secondHead.data) return false;
            firstHead = firstHead.next;
            secondHead = secondHead.next;
        }
        return true;
        
    }
}

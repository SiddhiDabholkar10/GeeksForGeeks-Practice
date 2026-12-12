/**
 * Problem Link : https://practice.geeksforgeeks.org/problems/rearrange-linked-list-in-place/1
 * Platform     : GFG
 * Difficulty   : Medium
 */

/* Structure of linked list Node
class Node {
    int data;
    Node next;
    Node(int key) {
        data = key;
        next = null;
    }
}*/

class Solution {
    public Node inPlace(Node root) {
        // code Here
        if(root==null || root.next ==null) return root;
        
        Node fast = root;
        Node slow = root;
        
        while(fast!=null && fast.next!=null){
            slow = slow.next;
            fast = fast.next.next;
        }
        Node prev = null;
        Node curr = slow;
        
        while(curr!=null){
            Node _next = curr.next;
            
            //reverse
            curr.next = prev;
            
            // move prev ahead, move curr ahead
            prev = curr;
            curr = _next;
            
        }
        Node first = root;
        Node second = prev;
        while(second.next!=null){
            Node nextFirst = first.next;
            Node nextsecond = second.next;
            
            first.next = second;
            second.next = nextFirst;
            
            first = nextFirst;
            second = nextsecond;
        }
        return root;
        
        
    }
}

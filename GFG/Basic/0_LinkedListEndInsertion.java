/**
 * Problem Link : https://practice.geeksforgeeks.org/problems/linked-list-insertion-1587115620/1
 * Platform     : GFG
 * Difficulty   : Basic
 */



/*
class Node{
    int data;
    Node next;
    
    Node(int x){
        data = x;
        next = null;
    }
}
*/
class Solution
{
    //Function to insert a node at the beginning of the linked list.
    Node insertAtBeginning(Node head, int x)
    {
        // code here
        Node curr = new Node(x);
        curr.next = head;
        head = curr;
        return head;
    }
    
    //Function to insert a node at the end of the linked list.
    Node insertAtEnd(Node head, int x)
    {
        // code here
        Node curr = new Node(x);
        if(head == null){
            head = curr;
            
        }
        else{
        Node end = head;
        while(end.next!=null){
            end = end.next;
        }
        end.next = curr;
        end = curr;
        }
        return head;
    }
    
    
}

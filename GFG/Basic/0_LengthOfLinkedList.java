/**
 * Problem Link : https://practice.geeksforgeeks.org/problems/count-nodes-of-linked-list/1
 * Platform     : GFG
 * Difficulty   : Basic
 */

/*Complete the function below*/
/*
class Node{
    int data;
    Node next;
    Node(int a){  data = a; next = null; }
}*/

class Solution
{
    //Function to count nodes of a linked list.
    public static int getCount(Node head)
    {
        
        //Code here
        int len = 0;
        Node temp = head;
        while(temp.next!=null){
            len++;
            temp = temp.next;
        }
        len++;
        return len;
    }
}

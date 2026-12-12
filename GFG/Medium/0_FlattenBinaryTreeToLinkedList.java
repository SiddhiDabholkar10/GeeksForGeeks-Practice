/**
 * Problem Link : https://practice.geeksforgeeks.org/problems/flatten-binary-tree-to-linked-list/1
 * Platform     : GFG
 * Difficulty   : Medium
 */

/* Binary Tree Node Structure
class Node{
    int data;
    Node left;
    Node right;
    Node(int data){
        this.data = data;
        left = null;
        right = null;
    }
}
*/
class Solution {
    public static void flatten(Node root) {
        // code here
        Node curr = root;
        while(curr!=null){
            if(curr.left!=null){
                Node prev = curr.left;
                while(prev.right!=null){
                    prev = prev.right;
                }
                prev.right = curr.right;
                curr.right = curr.left;
                curr.left=null;
            }
             curr = curr.right;
            
            
        }
       
        
    }
}

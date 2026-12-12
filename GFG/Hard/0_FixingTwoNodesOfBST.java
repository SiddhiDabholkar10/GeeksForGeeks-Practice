/**
 * Problem Link : https://practice.geeksforgeeks.org/problems/fixed-two-nodes-of-a-bst/1
 * Platform     : GFG
 * Difficulty   : Hard
 */

/* Structure of a Binary Search Tree node
class Node {
    int data;
    Node left;
    Node right;

    Node(int val) {
        data = val;
        left = right = null;
    }
} */
class Solution {
    Node prev;
    Node first;
    Node middle;
    Node last;
    public void inorder(Node root){
        if(root == null) return;
        inorder(root.left);
        if(prev!=null && root.data<prev.data){   // 2  6(prev)  4(root)  5  3(last)  7
            if(first == null){
                first = prev;
                middle = root;
            }
            else{
                last = root;
            }
                
        }
        prev = root;
        inorder(root.right);
    }
    public Node correctBST(Node root) {
        // code here
        prev=first=middle=last = null;
        inorder(root);
        if(first!=null && last!=null){
            int temp = first.data;
            first.data = last.data;
            last.data = temp;
        }
        else if(first!=null && middle!=null){
            int temp = first.data;
            first.data = middle.data;
            middle.data =  temp;
        }
        return root;
        
    }
};

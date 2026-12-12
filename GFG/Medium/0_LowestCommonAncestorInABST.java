/**
 * Problem Link : https://practice.geeksforgeeks.org/problems/lowest-common-ancestor-in-a-bst/1
 * Platform     : GFG
 * Difficulty   : Medium
 */

/* Structure of a Binary Search Tree node
class Node {
    int data;
    Node left;
    Node right;

    Node(int data) {
        this.data = data;
        left = null;
        right = null;
    }
}
*/

class Solution {
    public Node findLCA(Node root, Node n1, Node n2) {
        // code here
        if(root==null) return null;
        if(n1.data > root.data && n2.data> root.data) return findLCA(root.right, n1, n2);
        if(n1.data < root.data && n2.data< root.data)  return findLCA(root.left, n1, n2);
        return root;
        
    }
}

/**
 * Problem Link : https://practice.geeksforgeeks.org/problems/largest-bst/1
 * Platform     : GFG
 * Difficulty   : Hard
 */

/* Structure of a Binary Search Tree node
class Node {
    int data;
    Node left, right;
    public Node(int d) {
     data = d;
     left = right = null;
   }
} */

class NodeValue{
    int minNode, maxNode, maxSize;
    public NodeValue(int minNode, int maxNode, int maxSize){
        this.minNode = minNode;
        this.maxNode = maxNode;
        this.maxSize = maxSize;
    }
}

class Solution {
    public NodeValue helper(Node root){
        if(root == null) return new NodeValue(Integer.MAX_VALUE, Integer.MIN_VALUE, 0);
        NodeValue left = helper(root.left);
        NodeValue right = helper(root.right);
        if(left.maxNode < root.data  && root.data < right.minNode){
            //this is valid BST
            return new NodeValue(Math.min(left.minNode,root.data), Math.max(right.maxNode, root.data),left.maxSize+right.maxSize+1);
        }
        //Not bst on that node
        return new NodeValue(Integer.MIN_VALUE, Integer.MAX_VALUE, Math.max(left.maxSize, right.maxSize));
        
    }
    public int largestBst(Node root) {
        // code here
        return helper(root).maxSize;
    }
}

/**
 * Problem Link : https://practice.geeksforgeeks.org/problems/tilt-of-binary-tree/1
 * Platform     : GFG
 * Difficulty   : Easy
 */

/*
class Node {
    int data;
    Node left, right;

    public Node(int data){
        this.data = data;
    }
}
*/
class Solution {
    int tilt = 0;
    public int returnSum_updateTilt(Node node){
        if(node == null) return 0;
        int left = returnSum_updateTilt(node.left);
        int right = returnSum_updateTilt(node.right);
        tilt += Math.abs(left - right);
        return node.data + left + right;
    }
    public int tiltTree(Node root) {
        // code here
        returnSum_updateTilt(root);
        return tilt;
        
    }
}

/**
 * Problem Link : https://practice.geeksforgeeks.org/problems/preorder-to-postorder4423/1
 * Platform     : GFG
 * Difficulty   : Medium
 */

/*
class Node {
    int data;
    Node left, right;

    Node(int val) {
        data = val;
        left = right = null;
    }
}
*/

class Solution {
    int i=0;
    public Node preToBST(int pre[]) {
        // code here
        i=0;
        return build(pre, Integer.MAX_VALUE);
        
    }
    public Node build(int A[], int bound){
        if(i>=A.length || A[i]>bound) return null;
        Node root = new Node(A[i++]);
        root.left = build(A,root.data);
        root.right = build(A,bound);
        return root;
        
        
    }
}

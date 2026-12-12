/**
 * Problem Link : https://practice.geeksforgeeks.org/problems/children-sum-parent/1
 * Platform     : GFG
 * Difficulty   : Medium
 */

/* Node Structure
class Node{
    int data;
    Node left, right;
    Node(int key)
    {
        data = key;
        left = right = null;
    }
} */
class Solution {
    public boolean isSumProperty(Node root) {
        //  code here
        if(root == null) return true;
        if(root.left == null && root.right == null) return true;
        int leftValue = root.left !=null  ? root.left.data : 0;
        int rightValue = root.right != null ? root.right.data : 0;
        return root.data == leftValue + rightValue && isSumProperty(root.left) && isSumProperty(root.right);

    }
}

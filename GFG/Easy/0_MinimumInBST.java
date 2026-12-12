/**
 * Problem Link : https://practice.geeksforgeeks.org/problems/minimum-element-in-bst/1
 * Platform     : GFG
 * Difficulty   : Easy
 */

/*
Definition for Node
class Node {
    int data;
    Node left;
    Node right;
    Node(int data) {
        this.data = data;
        left = right = null;
    }
}
*/

class Solution {
    public int minValue(Node root) {
        // code here
        while(root.left!=null){
            root = root.left;
        }
        return root.data;
    }
}

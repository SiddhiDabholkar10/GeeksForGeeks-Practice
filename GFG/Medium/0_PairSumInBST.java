/**
 * Problem Link : https://practice.geeksforgeeks.org/problems/find-a-pair-with-given-target-in-bst/1
 * Platform     : GFG
 * Difficulty   : Medium
 */

/* Binary Tree Node Structure
class Node {
    int data;
    Node left, right;

    public Node(int d) {
        data = d;
        left = right = null;
    }
}
*/

class BSTIterator{
    private Stack<Node> stack = new Stack<Node>();
    boolean reverse = true;
    public BSTIterator(Node root, boolean isReverse){
        reverse = isReverse;
        pushAll(root);
        
    }
    public void pushAll(Node node){
        while(node!=null){
            stack.push(node);
            if(!reverse)  node=node.left; //go to left depth first - inorder -  LRoR
            else node = node.right; // else go to right depth first - reverse inorder - RRoL
        }
    }
    public boolean hasNext(){
        return !stack.isEmpty();
    }
    public int next(){
        Node tempNode = stack.pop();
        if(!reverse) pushAll(tempNode.right);
        else pushAll(tempNode.left);
        return tempNode.data
;    }
}
class Solution {
    boolean findTarget(Node root, int target) {
        // Write your code here
        BSTIterator l = new BSTIterator(root, false);
        BSTIterator r = new BSTIterator(root,true);
        int i = l.next();
        int j = r.next();
        while(i<j){
            if(i+j==target) return true;
            else if(i+j<target) i=l.next();
            else j=r.next();
        }
        return false;
        
    }
}

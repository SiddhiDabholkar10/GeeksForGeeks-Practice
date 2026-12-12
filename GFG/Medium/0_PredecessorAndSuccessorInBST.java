/**
 * Problem Link : https://practice.geeksforgeeks.org/problems/predecessor-and-successor/1
 * Platform     : GFG
 * Difficulty   : Medium
 */

/* Structure of a Binary Search Tree node
class Node {
    int data;
    Node left, right;
    Node(int x) {
        data = x;
        left = right = null;
    }
} */

class Solution {
    public Node rightMostOfLeftSubtree(Node node){
        while(node.right != null){
            node = node.right;
        }
        return node;
        
    }
    public Node leftMostOfRightSubtree(Node node){
        while(node.left != null){
            node = node.left;
        }
        return node;
        
    }
    public ArrayList<Node> findPreSuc(Node root, int key) {
        // code here
        Node curr = root;
        Node pre=null,suc = null;
        while(curr!=null){
            if(curr.data<key){
                pre = curr;
                //look for pre with greater value
                curr = curr.right;
            }
            else if(curr.data>key){
                suc = curr;
                curr = curr.left;
                
            }
            else{
                if(curr.left!=null){
                    pre = rightMostOfLeftSubtree(curr.left);
                }
                if(curr.right!=null){
                    suc = leftMostOfRightSubtree(curr.right);
                }
                break;
            }
        }
        ArrayList<Node> result = new ArrayList<>();
        result.add(pre);
        result.add(suc);
        return result;
        
    }
}

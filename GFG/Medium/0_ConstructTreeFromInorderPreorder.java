/**
 * Problem Link : https://practice.geeksforgeeks.org/problems/construct-tree-1/1
 * Platform     : GFG
 * Difficulty   : Medium
 */

/* Structure of a Tree Node
class Node {
	int data;
	Node left, right;
	
	Node(int val) {
		data = val;
		left = right = null;
	}
} */

class Solution {
	public static Node buildTree(int inorder[], int preorder[]) {
		// code here
		Map<Integer,Integer> inorder_indexmap = new HashMap<>();
		for(int i=0;i<inorder.length;i++){
		    inorder_indexmap.put(inorder[i],i);
		}
		Node root = buildTree(inorder,0,inorder.length-1,preorder,0,preorder.length-1,inorder_indexmap);
		return root;
		
		
	}
	public static Node buildTree(int inorder[], int inStart, int inEnd, int preorder[], int preStart, int preEnd, Map<Integer,Integer> inorder_indexmap){
	    
	    if(inStart>inEnd || preStart>preEnd) return null;
	    Node root = new Node(preorder[preStart]);
	    int inRoot_index = inorder_indexmap.get(root.data);
	    int numsToLeftOfRoot = inRoot_index - inStart;
	    root.left = buildTree(inorder, inStart ,inRoot_index-1, preorder, preStart+1, preStart+numsToLeftOfRoot, inorder_indexmap);
	    root.right = buildTree(inorder,inRoot_index+1, inEnd, preorder, preStart+numsToLeftOfRoot+1, preEnd, inorder_indexmap);
	    
	    return root;
	}
}

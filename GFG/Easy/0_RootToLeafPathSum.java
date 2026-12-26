/**
 * Problem Link : https://practice.geeksforgeeks.org/problems/root-to-leaf-path-sum/1
 * Platform     : GFG
 * Difficulty   : Easy
 */

/* A Binary Tree node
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
	boolean hasPathSum(Node root, int target) {
		// code here
		if(root == null) return false;
		if(root.left == null && root.right == null){
		    return target == root.data;
		}
		boolean left = hasPathSum(root.left, target - root.data);
		boolean right = hasPathSum(root.right, target - root.data);
		return left || right;
	}
}

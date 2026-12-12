/**
 * Problem Link : https://practice.geeksforgeeks.org/problems/root-to-leaf-paths-sum/1
 * Platform     : GFG
 * Difficulty   : Medium
 */

/* Node is as follows:
class Tree
{
    int data;
    Tree left,right;
    Tree(int d){
        data = d;
        left = null;
        right = null;
    }
}*/
class Solution {
    public static void dfs(Node node, String pathSum, List<String> sums){
        if(node == null) return;
        pathSum += node.data;
        if(node.left == null && node.right == null) {
            sums.add(pathSum);
            return;
        }
        dfs(node.left,pathSum, sums);
        dfs(node.right,pathSum,sums);
    }
    public static int treePathsSum(Node root) {
        // code here
        String pathSum = "";
        List<String> sums = new ArrayList<>();
        dfs(root, pathSum, sums);
        int result = 0;
        for (String x : sums) {
                   result += Integer.parseInt(x);
               }
       return result;
        
    }
}

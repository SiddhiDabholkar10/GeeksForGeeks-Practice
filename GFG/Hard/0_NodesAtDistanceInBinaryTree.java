/**
 * Problem Link : https://practice.geeksforgeeks.org/problems/nodes-at-given-distance-in-binary-tree/1
 * Platform     : GFG
 * Difficulty   : Hard
 */

/* Structure of Binary Tree Node
class Node {
    public int data;
    public Node left;
    public Node right;

    public Node(int val) {
        data = val;
        left = null;
        right = null;
    }
};
*/
class Solution {
    public void markParents(Node root,Map<Node,Node> parent_track){
        if(root == null) return;
        Queue<Node> queue = new LinkedList<>();
        queue.offer(root);
        while(!queue.isEmpty()){
            Node curr = queue.poll();
            if(curr.left!=null){
                parent_track.put(curr.left,curr);
                queue.offer(curr.left);
            }
            if(curr.right!=null){
                parent_track.put(curr.right,curr);
                queue.offer(curr.right);
            }
        }
        
    }
    public Node findTarget(Node root, int target) {
        if (root == null || root.data == target) return root;

        Node left = findTarget(root.left, target);
        if (left != null) return left;

        return findTarget(root.right, target);
    }
    public ArrayList<Integer> kDistanceNodes(Node root, int target, int k) {
        // code here
        ArrayList<Integer> result = new ArrayList<>();
        if(root == null)  return result;
        Map<Node,Node> parent_track = new HashMap<>();
        markParents(root,parent_track);
        Queue<Node> queue = new LinkedList<>();
        Node targetNode = findTarget(root, target);
        queue.offer(targetNode);
        Set<Node> visited = new HashSet<>();
        visited.add(targetNode);
        int curr_level = 0;
        while(!queue.isEmpty()){
            int size = queue.size();
            if(curr_level == k) break;
           
            for(int i=0;i<size;i++){
                Node curr = queue.poll();
                if(curr.left!=null && !visited.contains(curr.left)){
                    queue.offer(curr.left);
                    visited.add(curr.left);
                }
                if(curr.right!=null && !visited.contains(curr.right)){
                    queue.offer(curr.right);
                    visited.add(curr.right);
                }
                if(parent_track.get(curr)!= null && !visited.contains(parent_track.get(curr))){
                    queue.offer(parent_track.get(curr));
                    visited.add(parent_track.get(curr));
                }
                
            }
            curr_level ++;
        }
        while(!queue.isEmpty()){
            result.add(queue.poll().data);
        }
        Collections.sort(result);
        return result;
        
        
        
    }
}

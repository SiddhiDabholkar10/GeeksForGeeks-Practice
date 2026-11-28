/**
 * Problem Link : https://practice.geeksforgeeks.org/problems/next-greater-element/1
 * Platform     : GFG
 * Difficulty   : Medium
 */

class Solution {
    public ArrayList<Integer> nextGreater(int[] arr) {
        // code here
        int n = arr.length;
        int[] result = new  int[n];
        Deque<Integer> st = new ArrayDeque<>();
        for(int i=2*n-1;i>=0;i--){
            while(!st.isEmpty() && st.peek()<=arr[i%n]){
                st.pop();
            }
            //in real array?
            if(i<n){
                result[i%n] = st.isEmpty() ? -1 : st.peek();
            }
            st.push(arr[i%n]);
        }
       ArrayList<Integer> list = new ArrayList<>();
       for (int num : result) {
           list.add(num); // Autoboxes int to Integer
       }
       return list;
    }
}

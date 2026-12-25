/**
 * Problem Link : https://practice.geeksforgeeks.org/problems/find-median-in-a-stream-1587115620/1
 * Platform     : GFG
 * Difficulty   : Medium
 */

class Solution {
    PriorityQueue<Integer> lower = new PriorityQueue<>((a,b)->Integer.compare(b,a));
    PriorityQueue<Integer> upper = new PriorityQueue<>((a,b)->Integer.compare(a,b));
    
    public void add_nums(int val){
        if ( lower.isEmpty() || val <= lower.peek()){
            lower.offer(val);
        }
        else{
            upper.offer(val);
        }
        
        //size
        if(lower.size() > upper.size() + 1){
            upper.offer(lower.poll());
        }
        else if(upper.size() > lower.size()){
            lower.offer(upper.poll());
        }
    }
    
    public double get_median(){
        if (lower.size() == upper.size()) return ((double) lower.peek() + upper.peek()) / 2;
        return lower.peek();
    }
    public ArrayList<Double> getMedian(int[] arr) {
        // code here
        ArrayList<Double> medians = new ArrayList<>();
        for (int num: arr){
            add_nums(num);
            medians.add(get_median());
        }
        
        return medians;
        
        
    }
}

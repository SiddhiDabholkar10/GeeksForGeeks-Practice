/**
 * Problem Link : https://practice.geeksforgeeks.org/problems/the-painters-partition-problem1535/1
 * Platform     : GFG
 * Difficulty   : Hard
 */

class Solution {
    public int countPainters(int[] arr, int max_units){
        int count = 1;
        int painter_units = 0;
        for(int n: arr){
            if(n+painter_units <= max_units){
                painter_units+=n;
            }
            else{
                count +=1;
                painter_units = n;
            }
        }
        return count;
    }
    
    public int minTime(int[] arr, int k) {
        // code here
        int low = Arrays.stream(arr).max().getAsInt();
        int high = Arrays.stream(arr).sum();
        
        while(low<=high){
           
            int mid = low + (high - low) / 2;
            int painters_allocated = countPainters(arr, mid);
            if(painters_allocated > k){
                low = mid+1;
            }else{
                high = mid-1;
            }
        }
        return low;
        
    }
}

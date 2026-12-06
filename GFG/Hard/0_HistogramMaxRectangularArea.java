class Solution {
    public static int getMaxArea(int arr[]) {
        // code here
        int maxArea=0;
        int n = arr.length;
        Deque<Integer> st = new ArrayDeque<>();
        for(int i=0;i<n;i++){ 
            while(!st.isEmpty() && arr[st.peek()]>arr[i]){
                int popped_index = st.pop();
                int nse = i;
                int pse = st.isEmpty() ? -1: st.peek();
                maxArea = Math.max(maxArea, arr[popped_index] * (nse-pse-1));
            }
            st.push(i);
        }
        while(!st.isEmpty()){
            int popped_index = st.pop();
            int nse = n;
            int pse = st.isEmpty() ? -1: st.peek();
            maxArea = Math.max(maxArea, arr[popped_index]*(nse-pse-1));
        }
        return maxArea; 
    }
}

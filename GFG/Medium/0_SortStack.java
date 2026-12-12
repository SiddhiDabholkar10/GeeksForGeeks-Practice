/**
 * Problem Link : https://practice.geeksforgeeks.org/problems/sort-a-stack/1
 * Platform     : GFG
 * Difficulty   : Medium
 */

class Solution {
    
    public void insertStack(Stack<Integer> smallStack, int poppedVal){
        
        if(smallStack.isEmpty() || poppedVal>=smallStack.peek()){
            smallStack.push(poppedVal);
            return;
        }
        int val = smallStack.pop();
        insertStack(smallStack,poppedVal);
        smallStack.push(val);
        
        
    }
    public void sortStack(Stack<Integer> st) {
        // code here
        if(!st.isEmpty()){
            int temp = st.pop();
            sortStack(st);
            insertStack(st,temp);
        }
        
        
    }
}

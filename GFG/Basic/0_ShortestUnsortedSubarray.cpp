/**
 * Problem Link : https://practice.geeksforgeeks.org/problems/shortest-un-ordered-subarray3634/1
 * Platform     : GFG
 * Difficulty   : Basic
 */



class Solution{
  public:
  bool increase(int a[],int n){
      for(int i=0;i<n-1;i++){
          if(a[i]>a[i+1]){
              return false;
          }
      }
      return true;
  }
  bool decrase(int a[],int n){
      for(int i=0;i<n-1;i++){
          if(a[i]<a[i+1]){
              return false;
          }
      }
      return true;
  }
    int shortestUnorderedSubarray(int a[], int n)
    {
        if(increase(a,n)==true){
            return 0;
        }
        if(decrase(a,n)==true){
            return 0;
        }
        return 3;
    }
};

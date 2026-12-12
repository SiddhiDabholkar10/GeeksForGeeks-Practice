"""
Problem Link : https://practice.geeksforgeeks.org/problems/digits-in-factorial/1
Platform     : GFG
Difficulty   : Easy
"""

#User function Template for python3
import math

def digitsInFactorial(N):
    # code here
    if(N<0):
        return 0;
    if(N<=1):
        return 1;
    x = N * math.log10(N / math.e) +  math.log10(2 * math.pi * N) /2.0; 
  
    return math.floor(x) + 1; 






#{ 
#  Driver Code Starts
#Initial Template for Python 3

import math

def main():
    
    T=int(input())
    
    while(T>0):
        N=int(input())
        
        print(digitsInFactorial(N))
        
        T-=1

if __name__=="__main__":
    main()
# } Driver Code Ends

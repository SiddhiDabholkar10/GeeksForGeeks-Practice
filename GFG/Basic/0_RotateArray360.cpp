/**
 * Problem Link : https://practice.geeksforgeeks.org/problems/rotate-array-by-n-elements/1
 * Platform     : GFG
 * Difficulty   : Basic
 */

#include <iostream>
using namespace std;

int main() {
	//code
	int t;
	cin>>t;
	while(t--){
	    unsigned int n,d;
	    cin>>n>>d;
	    int a[n];
	    for(unsigned int i=0;i<n;i++){
	        cin>>a[(i+n-d)%n];
	    }
	    for(unsigned int i=0;i<n;i++){
	        cout<<a[i]<<" ";
	        
	    }
	   cout<<"\n";
	}
	return 0;
}

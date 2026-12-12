/**
 * Problem Link : https://practice.geeksforgeeks.org/problems/absolute-difference-11156/1
 * Platform     : GFG
 * Difficulty   : Basic
 */


class Solution{
  public:
    bool isDiff1(long long n) {
        while (n / 10) {
            int dig1 = n % 10;
            int dig2 = (n / 10) % 10;
            if (abs(dig1 - dig2) != 1)
                return false;
    
            n = n / 10;
        }
        return true;
    }
    
    
    vector<long long> getDigitDiff1AndLessK(long long *arr, int n, long long k) {
        vector<long long> ans;
        for (int i = 0; i < n; i++) {
            if (isDiff1(arr[i]) && arr[i] < k && arr[i] >= 10) {
                ans.push_back(arr[i]);
            }
        }
        return ans;
    }
};

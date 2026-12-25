1class Solution {
2    public boolean isThree(int n) {
3          int count = 0 ;
4        for (int i = 1; i <= n; i++) if(n%i == 0) count++;
5        if(count==3)return true;
6        else return false;
7    }
8}
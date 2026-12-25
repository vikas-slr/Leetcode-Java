1class Solution {
2    public boolean isPalindrome(int x) {
3        if(x<0 || (x%10==0 && x!=0)) return false;
4        int revNum = 0 , temp=x;
5        while(temp!=0){
6           int revDigit = temp%10;
7           revNum = revNum*10 + revDigit;
8           temp /= 10; 
9        }
10        if(revNum==x || x==0) return true;
11        else return false;
12    }
13}
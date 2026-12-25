1class Solution {
2    public int reverse(int x) {
3      long revNum = 0;
4        while(x!=0){
5            int revDigit = x%10;
6            revNum= revNum * 10 +revDigit;
7            x/=10;
8        }
9       if(revNum<=2147483647 && revNum>=-2147483648) return (int)revNum;
10       else return 0;
11    }
12}
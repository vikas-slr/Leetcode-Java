1class Solution {
2    public int subtractProductAndSum(int n) {
3
4        int sum = 0;
5        int product = 1;
6        for(int digit = 0 ; n!=0 ; n/=10){
7            digit = n%10;
8            sum += digit;
9            product *= digit;
10
11        }
12       return product-sum;
13    }
14}
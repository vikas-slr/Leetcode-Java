1class Solution {
2    public int reachNumber(int target) {
3          target = Math.abs(target);
4          int sum = 0;
5          int step = 0;
6          while (sum<target) {
7            step++;
8            sum+=step;
9          }
10
11          while ((target-sum)%2!=0) {
12            step++;
13            sum+=step;
14          }
15          return step;
16    }
17}
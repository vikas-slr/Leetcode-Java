1class Solution {
2    public int searchInsert(int[] nums, int target) {
3        int start = 0;
4        int end = nums.length-1;
5        int middle = (start+end)/2;
6        
7        while (start<=end) {
8            if(nums[middle] > target){
9                end=middle-1;
10                middle=(start+end)/2;
11            }
12                             
13            else if(nums[middle] < target){
14                start=middle+1;
15                middle=(start+end)/2;
16            }
17            else return middle;
18        }
19        if(end<0||start<0) return middle;
20        else return middle+1;
21    }
22}
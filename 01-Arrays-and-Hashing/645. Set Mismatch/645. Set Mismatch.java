1class Solution {
2    public int[] findErrorNums(int[] nums) {
3        int i = 0;
4        while (i<nums.length) {
5
6            int correct = nums[i]-1;
7            
8            if( (correct<nums.length) && (nums[i] != nums[correct]) ){
9                int temp = nums[correct];
10                nums[correct] = nums[i];
11                nums[i] = temp;
12            }
13            else i++;
14            
15        }
16        int j = 1;
17        while(j<=nums.length){
18            if(nums[j-1]!=j) break;
19            j++;
20}
21        return new int[] {nums[j-1],j};
22    }
23}
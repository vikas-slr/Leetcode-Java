1class Solution {
2    public int missingNumber(int[] nums) {
3        int i = 0;
4        while (i<nums.length) {
5
6            int correct = nums[i];
7            
8            if( (correct<nums.length) && (nums[i] != nums[correct]) ){
9                int temp = nums[correct];
10                nums[correct] = nums[i];
11                nums[i] = temp;
12            }
13            else i++;
14            
15        }
16        
17        int j = 0;
18        while(j<nums.length){
19            if(nums[j]!=j) break;
20            j++;
21        }
22        return j;
23    }
24}
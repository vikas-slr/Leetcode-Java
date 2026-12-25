1class Solution {
2    public List<Integer> findDisappearedNumbers(int[] nums) {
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
16        List<Integer> list = new ArrayList<Integer>();
17        int j = 1;
18        while(j<=nums.length){
19            if(nums[j-1]!=j) list.add(j);
20            j++;
21}
22        return list;
23    }
24}